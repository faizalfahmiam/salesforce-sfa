package com.sfasm.ui.product

import android.app.Application
import android.content.Context
import androidx.lifecycle.*
import com.sfasm.base.BaseModel
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.request.CartRequest
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.Cart
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.NewCustomerResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.repository.CartRepository
import com.sfasm.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel(application: Application) : AndroidViewModel(application) {

    private val productRepo = ProductRepository()
    private val cartRepo = CartRepository()
    val productsResult: MutableLiveData<BaseResponse<BaseModel<ProductResponse>>> = MutableLiveData()
    val DetailProductsResult: MutableLiveData<BaseResponse<BaseModel<DetailProduct>>> = MutableLiveData()
    val messageResult: MutableLiveData<BaseResponse<BaseModel<MutableList<Cart>>>> = MutableLiveData()
    fun getProductItems(page:Int,context: Context) {
        productsResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = productRepo.getProducts(page,context)
                if (response?.code() == 200) {
                    productsResult.value = BaseResponse.Success(response.body())
                } else {
                    productsResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                productsResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun getDetailProduct(id:String,context: Context) {
        DetailProductsResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = productRepo.getDetailProduct(id,context)
                if (response?.code() == 200) {
                    DetailProductsResult.value = BaseResponse.Success(response.body())
                } else {
                    DetailProductsResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                DetailProductsResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun searchProduct(key:String,context: Context,page:Int) {
        productsResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val param=ProductRequest(
                    name = key
                )
                val response = productRepo.searchProduct(page,context,param)
                if (response?.code() == 200) {
                    productsResult.value = BaseResponse.Success(response.body())
                } else {
                    productsResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                productsResult.value = BaseResponse.Error(ex.message)
            }
        }
    }

    fun addToCart(param: CartRequest, context: Context) {
        messageResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = cartRepo.addCart(context,param)
                if (response?.code() == 200) {
                    messageResult.value = BaseResponse.Success(response.body())
                } else {
                    messageResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                messageResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
}