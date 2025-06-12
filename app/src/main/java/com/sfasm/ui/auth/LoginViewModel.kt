package com.sfasm.ui.auth

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.lifecycle.*
import com.sfasm.base.BaseModel
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.repository.UserRepository
import com.sfasm.utils.SessionManager
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val userRepo = UserRepository()
    val loginResult: MutableLiveData<BaseResponse<BaseModel<LoginResponse>>> = MutableLiveData()

    fun loginUser(username: String, pwd: String) {
        loginResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {

                val loginRequest = LoginRequest(
                    password = pwd,
                    username = username
                )
                val response = userRepo.loginUser(loginRequest = loginRequest)
                if (response?.code() == 200) {
                    loginResult.value = BaseResponse.Success(response.body())
                } else {
                    loginResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                loginResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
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

            } catch (ex: Exception) {
                loginResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
}