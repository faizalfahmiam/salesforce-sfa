package com.sfasm.ui.home

import android.app.Application
import android.content.Context
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import android.util.Log
import androidx.lifecycle.*
import com.sfasm.base.BaseModel
import com.sfasm.base.BaseResponse
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.CustomerResponse
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.HomeResponse
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.repository.CustomerRepository
import com.sfasm.repository.ProductRepository
import com.sfasm.repository.UserRepository
import com.sfasm.ui.auth.LoginActivity
import com.sfasm.utils.SessionManager
import kotlinx.coroutines.launch
class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val userRepo = UserRepository()
    val loginResult: MutableLiveData<BaseResponse<BaseModel<LoginResponse>>> = MutableLiveData()
    fun refreshToken(context: Context) {
        loginResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val token ="Bearer "+ SessionManager.getToken(context)
                val response = userRepo.refreshToken(token)
                if (response?.code() == 200) {
                    loginResult.value = BaseResponse.Success(response.body())
                } else {
                    loginResult.value = BaseResponse.Error(response?.message())
                }
                if(response?.code() == 401){
                    SessionManager.clearData(context)
                    val intent = Intent(context, LoginActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                    intent.addFlags(FLAG_ACTIVITY_NO_HISTORY)
                    context.startActivity(intent)
                }
            } catch (ex: Exception) {
                loginResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    private val customerRepo = CustomerRepository()
    val customerResult: MutableLiveData<BaseResponse<BaseModel<HomeResponse>>> = MutableLiveData()
    fun getCustomers(context: Context) {
        customerResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = customerRepo.getCustomerHome(context)
                if (response?.code() == 200) {
                    customerResult.value = BaseResponse.Success(response.body())
                } else {
                    customerResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                customerResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun getUser(context: Context){
        val data = SessionManager.getDataUSer(context)
        if(data==null){

        }
        Log.e("user", data.toString())
    }
}