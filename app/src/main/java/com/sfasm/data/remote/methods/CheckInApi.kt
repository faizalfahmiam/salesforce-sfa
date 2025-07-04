package com.sfasm.data.remote.methods

import com.sfasm.base.BaseModel
import com.sfasm.data.remote.request.CheckInRequest
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.response.CheckIn
import com.sfasm.networking.ApiClient
import com.sfasm.data.remote.response.CheckinResponse
import com.sfasm.data.remote.response.DetailCheckIn
import com.sfasm.data.remote.response.NewCustomerResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface CheckInApi {

    @GET("api-sfa-android/v1/customer-assignment-details/summary")
    suspend fun getCheckIn(@Header("Authorization") token: String,
                            @Query("page") page: Int,
                            @Query("size") limit: Int): Response<BaseModel<CheckinResponse>>
    @GET("api-sfa-android/v1/customer-assignment-details/{id}")
    suspend fun getDetailCheckIn(@Header("Authorization") token: String,@Path("id") id:String): Response<BaseModel<DetailCheckIn>>
    @POST("api-sfa-android/v1/customer-assignment-details/{id}/check-in")
    suspend fun saveCheckIn(@Header("Authorization") token: String,@Body param: CheckInRequest,@Path("id") id:String):Response<BaseModel<CheckIn>>


    @GET("api-sfa-android/v1/check-in/search")
    suspend fun searchCheckIns(@Header("Authorization") token: String,
                               @Query("name") name: String,
                               @Query("page") page: Int,
                               @Query("size") limit: Int): Response<BaseModel<CheckinResponse>>
    companion object {
        fun getApi(): CheckInApi? {
            return ApiClient.client.create(CheckInApi::class.java)
        }
    }
}