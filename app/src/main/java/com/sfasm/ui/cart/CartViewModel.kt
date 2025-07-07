package com.sfasm.ui.cart

import android.app.Application
import android.content.Context
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import androidx.lifecycle.*
import com.sfasm.base.BaseModel
import com.sfasm.base.BaseResponse
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.request.qtyCartRequest
import com.sfasm.data.remote.response.Cart
import com.sfasm.data.remote.response.CheckinResponse
import com.sfasm.data.remote.response.CustomerResponse
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.repository.CartRepository
import com.sfasm.repository.CheckInRepository
import com.sfasm.repository.CustomerRepository
import com.sfasm.repository.ProductRepository
import com.sfasm.repository.UserRepository
import com.sfasm.ui.auth.LoginActivity
import com.sfasm.utils.SessionManager
import kotlinx.coroutines.launch
class CartViewModel(application: Application) : AndroidViewModel(application) {
    private val cartRepo = CartRepository()
    val cartResult: MutableLiveData<BaseResponse<BaseModel<MutableList<Cart>>>> = MutableLiveData()
    val deleteCartResult: MutableLiveData<BaseResponse<BaseModel<MutableList<Cart>>>> = MutableLiveData()
    val qtyCartResult: MutableLiveData<BaseResponse<BaseModel<MutableList<Cart>>>> = MutableLiveData()
    fun getListChart(page:Int,context: Context) {
        cartResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = cartRepo.getListCart(page,context)
                if (response?.code() == 200) {
                    cartResult.value = BaseResponse.Success(response.body())
                } else {
                    cartResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                cartResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun deleteChartItem(context: Context,id: String) {
        deleteCartResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = cartRepo.deleteCart(context,id)
                if (response?.code() == 200) {
                    deleteCartResult.value = BaseResponse.Success(response.body())
                } else {
                    deleteCartResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                deleteCartResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun updateQtyChartItem(context: Context,id: String,param: qtyCartRequest) {
        qtyCartResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = cartRepo.updateQtyCart(context,id,param)
                if (response?.code() == 200) {
                    qtyCartResult.value = BaseResponse.Success(response.body())
                } else {
                    qtyCartResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                qtyCartResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
}