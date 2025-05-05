package com.sfasm.data.remote.methods

import com.sfasm.networking.ApiClient
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.ProductResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.QueryMap

interface ProductApi {

    @GET("api-sfa-sm/cmb/product/items")
    suspend fun getProducts(@Header("Authorization") token: String,
                            @Query("page") page: Int,
                            @Query("size") limit: Int): Response<ProductResponse>
    @GET("api-sfa-sm/cmb/product/items/{id}")
    suspend fun getDetailProduct(@Header("Authorization") token: String,@Path("id") id:String): Response<DetailProduct>
    @GET("api-sfa-sm/cmb/product/items/search")
    suspend fun searchProducts(@Header("Authorization") token: String,
                               @Query("name") name: String,
                               @Query("page") page: Int,
                               @Query("size") limit: Int): Response<ProductResponse>
    companion object {
        fun getApi(): ProductApi? {
            return ApiClient.client.create(ProductApi::class.java)
        }
    }
}