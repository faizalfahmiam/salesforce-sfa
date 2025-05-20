package com.sfasm.data.remote.methods

import com.sfasm.networking.ApiClient
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.data.remote.response.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
interface UserApi {
    @POST("api-sfa-sm/auth/login")
    suspend fun loginUser(@Body loginRequest: LoginRequest): Response<LoginResponse>
    @GET("api-sfa-sm/auth/refresh-token")
    suspend fun refreshToken(@Header("Authorization") token: String): Response<LoginResponse>
    companion object {
        fun getApi(): UserApi? {
            return ApiClient.client.create(UserApi::class.java)
        }
    }
}