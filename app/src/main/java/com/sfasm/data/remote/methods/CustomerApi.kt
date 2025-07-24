package com.sfasm.data.remote.methods

import com.sfasm.base.BaseModel
import com.sfasm.networking.ApiClient
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.CustomerCategory
import com.sfasm.data.remote.response.CustomerCategoryResponse
import com.sfasm.data.remote.response.CustomerResponse
import com.sfasm.data.remote.response.DetailCustomer
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.HomeResponse
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.data.remote.response.NewCustomerResponse
import com.sfasm.data.remote.response.NewCustomersResponse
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

interface CustomerApi {

    @GET("api-sfa-android/v1/customers")
    suspend fun getCustomers(@Header("Authorization") token: String,
                            @Query("page") page: Int,
                            @Query("size") limit: Int): Response<BaseModel<CustomerResponse>>
    @GET("api-sfa-android/v1/customer-proposals")
    suspend fun getNewCustomers(@Header("Authorization") token: String,
                             @Query("page") page: Int,
                             @Query("size") limit: Int): Response<BaseModel<NewCustomersResponse>>
    @GET("api-sfa-android/v1/customers/{id}")
    suspend fun getDetailCustomer(@Header("Authorization") token: String,@Path("id") id:String): Response<BaseModel<DetailCustomer>>
    @GET("api-sfa-android/v1/customer-proposals/{id}")
    suspend fun getDetailNewCustomer(@Header("Authorization") token: String,@Path("id") id:String): Response<BaseModel<DetailCustomer>>
    @GET("api-sfa-android/v1/customers/search")
    suspend fun searchCustomers(@Header("Authorization") token: String,
                               @Query("name") name: String,
                               @Query("page") page: Int,
                               @Query("size") limit: Int): Response<BaseModel<CustomerResponse>>
    @GET("api-sfa-android/v1/customer-proposals/search")
    suspend fun searchNewCustomers(@Header("Authorization") token: String,
                                @Query("name") name: String,
                                @Query("page") page: Int,
                                @Query("size") limit: Int): Response<BaseModel<CustomerResponse>>
    @POST("api-sfa-android/v1/customer-proposals")
    suspend fun addNewCustomer(@Header("Authorization") token: String,@Body param: NewCustomerRequest):Response<BaseModel<NewCustomerResponse>>
    @GET("api-sfa-android/v1/customer-categories/get-select?type=1")
    suspend fun getCategoryCustomers(@Header("Authorization") token: String): Response<BaseModel<MutableList<CustomerCategory>>>

    @GET("api-sfa-android/v1/home")
    suspend fun getCustomersHome(@Header("Authorization") token: String): Response<BaseModel<HomeResponse>>
    @GET("api-sfa-android/v1/customer-proposals/search")
    suspend fun filterNewCustomers(@Header("Authorization") token: String,
                                   @Query("status") status: String,
                                   @Query("page") page: Int,
                                   @Query("size") limit: Int): Response<BaseModel<NewCustomersResponse>>
    companion object {
        fun getApi(): CustomerApi? {
            return ApiClient.client.create(CustomerApi::class.java)
        }
    }
}