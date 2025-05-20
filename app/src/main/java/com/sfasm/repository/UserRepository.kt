package com.sfasm.repository

import com.sfasm.data.remote.methods.UserApi
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.data.remote.response.LoginResponse
import retrofit2.Response

class UserRepository {

   suspend fun loginUser(loginRequest:LoginRequest): Response<LoginResponse>? {
      return  UserApi.getApi()?.loginUser(loginRequest = loginRequest)
    }
    suspend fun refreshToken(token:String): Response<LoginResponse>? {
        return  UserApi.getApi()?.refreshToken(token)
    }
}