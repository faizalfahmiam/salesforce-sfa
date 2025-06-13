package com.sfasm.ui.product

import android.app.Application
import android.content.Context
import androidx.lifecycle.*
import com.sfasm.base.BaseModel
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel(application: Application) : AndroidViewModel(application) {

    private val productRepo = ProductRepository()
    val productsResult: MutableLiveData<BaseResponse<BaseModel<ProductResponse>>> = MutableLiveData()
    val DetailProductsResult: MutableLiveData<BaseResponse<BaseModel<DetailProduct>>> = MutableLiveData()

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
}