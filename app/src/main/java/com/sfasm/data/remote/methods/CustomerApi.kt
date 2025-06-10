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

    @GET("api-sfa-sm/contact/customers")
    suspend fun getCustomers(@Header("Authorization") token: String,
                            @Query("page") page: Int,
                            @Query("size") limit: Int): Response<CustomerResponse>
    @GET("api-sfa-sm/v1/customer-proposal")
    suspend fun getNewCustomers(@Header("Authorization") token: String,
                             @Query("page") page: Int,
                             @Query("size") limit: Int): Response<BaseModel<NewCustomersResponse>>
    @GET("api-sfa-sm/contact/customers/{id}")
    suspend fun getDetailCustomer(@Header("Authorization") token: String,@Path("id") id:String): Response<DetailProduct>
    @GET("api-sfa-sm/v1/customer-proposal/{id}")
    suspend fun getDetailNewCustomer(@Header("Authorization") token: String,@Path("id") id:String): Response<BaseModel<DetailCustomer>>
    @GET("api-sfa-sm/contact/customers/search")
    suspend fun searchCustomers(@Header("Authorization") token: String,
                               @Query("name") name: String,
                               @Query("page") page: Int,
                               @Query("size") limit: Int): Response<CustomerResponse>
    @GET("api-sfa-sm/v1/customer-proposals/search")
    suspend fun searchNewCustomers(@Header("Authorization") token: String,
                                @Query("name") name: String,
                                @Query("page") page: Int,
                                @Query("size") limit: Int): Response<CustomerResponse>
    @POST("api-sfa-sm/v1/customer-proposal")
    suspend fun addNewCustomer(@Header("Authorization") token: String,@Body param: NewCustomerRequest):Response<NewCustomerResponse>
    @GET("api-sfa-sm/v1/contact/categories/get-select?type=1")
    suspend fun getCategoryCustomers(@Header("Authorization") token: String): Response<CustomerCategoryResponse>
    companion object {
        fun getApi(): CustomerApi? {
            return ApiClient.client.create(CustomerApi::class.java)
        }
    }
}