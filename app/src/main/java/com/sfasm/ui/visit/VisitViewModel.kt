package com.sfasm.ui.visit

import android.app.Application
import android.content.Context
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import androidx.lifecycle.*
import com.sfasm.base.BaseModel
import com.sfasm.base.BaseResponse
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.data.remote.request.CheckInRequest
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.CheckIn
import com.sfasm.data.remote.response.CheckinResponse
import com.sfasm.data.remote.response.CustomerResponse
import com.sfasm.data.remote.response.DetailCheckIn
import com.sfasm.data.remote.response.DetailCustomer
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.repository.CheckInRepository
import com.sfasm.repository.CustomerRepository
import com.sfasm.repository.ProductRepository
import com.sfasm.repository.UserRepository
import com.sfasm.ui.auth.LoginActivity
import com.sfasm.utils.SessionManager
import kotlinx.coroutines.launch
class VisitViewModel(application: Application) : AndroidViewModel(application) {
    private val checkInRepo = CheckInRepository()
    val checkInResult: MutableLiveData<BaseResponse<BaseModel<CheckinResponse>>> = MutableLiveData()
    val checkInRequestResult: MutableLiveData<BaseResponse<BaseModel<CheckIn>>> = MutableLiveData()
    val DetailcheckInResult: MutableLiveData<BaseResponse<BaseModel<DetailCheckIn>>> = MutableLiveData()
    fun getListCheckIn(page:Int,context: Context) {
        checkInResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = checkInRepo.getListCheckIn(page,context)
                checkInResult.value = BaseResponse.Success(response?.body())

            } catch (ex: Exception) {
                checkInResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun getDetailCheckIn(id:String,context: Context) {
        DetailcheckInResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = checkInRepo.getDetailCheckIn(id,context)
                DetailcheckInResult.value = BaseResponse.Success(response?.body())

            } catch (ex: Exception) {
                DetailcheckInResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun saveCheckIn(param: CheckInRequest, id:String,context: Context) {
        checkInRequestResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = checkInRepo.saveCheckIn(param,id,context)
                checkInRequestResult.value = BaseResponse.Success(response?.body())
            } catch (ex: Exception) {
                checkInRequestResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
}