package com.sfasm.data.remote.methods

import com.sfasm.base.BaseModel
import com.sfasm.networking.ApiClient
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.data.remote.response.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
interface UserApi {
    @POST("api-sfa-android/v1/auth/login")
    suspend fun loginUser(@Body loginRequest: LoginRequest): Response<BaseModel<LoginResponse>>
    @GET("api-sfa-android/v1/auth/refresh-token")
    suspend fun refreshToken(@Header("Authorization") token: String): Response<BaseModel<LoginResponse>>
    companion object {
        fun getApi(): UserApi? {
            return ApiClient.client.create(UserApi::class.java)
        }
    }
}