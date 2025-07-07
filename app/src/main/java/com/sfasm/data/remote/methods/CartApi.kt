package com.sfasm.data.remote.methods

import com.sfasm.base.BaseModel
import com.sfasm.data.remote.request.CartRequest
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.request.qtyCartRequest
import com.sfasm.data.remote.response.Cart
import com.sfasm.data.remote.response.CheckIn
import com.sfasm.networking.ApiClient
import com.sfasm.data.remote.response.CheckinResponse
import com.sfasm.data.remote.response.NewCustomerResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface CartApi {

    @GET("api-sfa-android/v1/carts")
    suspend fun getCart(@Header("Authorization") token: String,
                            @Query("page") page: Int,
                            @Query("size") limit: Int): Response<BaseModel<MutableList<Cart>>>
    @POST("api-sfa-android/v1/carts")
    suspend fun addCart(@Header("Authorization") token: String,@Body param: CartRequest):Response<BaseModel<MutableList<Cart>>>
    @DELETE("api-sfa-android/v1/carts/{sfaCartDetailId}")
    suspend fun deleteCart(@Header("Authorization") token: String,@Path("sfaCartDetailId") id:String):Response<BaseModel<MutableList<Cart>>>
    @PATCH("api-sfa-android/v1/carts/{sfaCartDetailId}")
    suspend fun updateQtyCart(@Header("Authorization") token: String,@Path("sfaCartDetailId") id:String,@Body param: qtyCartRequest):Response<BaseModel<MutableList<Cart>>>

    companion object {
        fun getApi(): CartApi? {
            return ApiClient.client.create(CartApi::class.java)
        }
    }
}