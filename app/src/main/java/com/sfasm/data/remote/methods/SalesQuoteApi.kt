package com.sfasm.data.remote.methods

import com.sfasm.base.BaseModel
import com.sfasm.data.remote.request.CartRequest
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.request.SalesQuoteRequest
import com.sfasm.data.remote.request.SalsesQuotVoid
import com.sfasm.data.remote.request.qtyCartRequest
import com.sfasm.data.remote.response.Cart
import com.sfasm.data.remote.response.CheckIn
import com.sfasm.networking.ApiClient
import com.sfasm.data.remote.response.CheckinResponse
import com.sfasm.data.remote.response.NewCustomerResponse
import com.sfasm.data.remote.response.SalesQuote
import com.sfasm.data.remote.response.SalesQuoteResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface SalesQuoteApi {

    @GET("api-sfa-android/v1/sales-quote")
    suspend fun getSalesQuote(@Header("Authorization") token: String,
                            @Query("page") page: Int,
                            @Query("size") limit: Int): Response<BaseModel<SalesQuoteResponse>>
    @GET("api-sfa-android/v1/sales-quote/search")
    suspend fun searchSalesQuote(@Header("Authorization") token: String,
                              @Query("page") page: Int,
                              @Query("size") limit: Int): Response<BaseModel<SalesQuoteResponse>>
    @POST("api-sfa-android/v1/sales-quote")
    suspend fun createSalesQuote(@Header("Authorization") token: String,@Body param: SalesQuoteRequest):Response<BaseModel<SalesQuote>>
    @PATCH("api-sfa-android/v1/sales-quote/{id}/void")
    suspend fun updateSalesQuoteVoid(@Header("Authorization") token: String,@Path("id") id:String,@Body param: SalsesQuotVoid):Response<BaseModel<SalesQuote>>
    @PATCH("api-sfa-android/v1/sales-quote/{id}")
    suspend fun updateSalesQuote(@Header("Authorization") token: String,@Path("id") id:String,@Body param: SalesQuoteRequest):Response<BaseModel<SalesQuote>>
    @GET("api-sfa-android/v1/sales-quote/{id}")
    suspend fun detailSalesQuote(@Header("Authorization") token: String,@Path("id") id:String):Response<BaseModel<SalesQuote>>

    companion object {
        fun getApi(): SalesQuoteApi? {
            return ApiClient.client.create(SalesQuoteApi::class.java)
        }
    }
}