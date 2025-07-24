package com.sfasm.repository

import android.content.Context
import com.sfasm.base.BaseModel
import com.sfasm.data.remote.methods.CustomerApi
import com.sfasm.data.remote.methods.ProductApi
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.CustomerCategory
import com.sfasm.data.remote.response.CustomerCategoryResponse
import com.sfasm.data.remote.response.CustomerResponse
import com.sfasm.data.remote.response.DetailCustomer
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.HomeResponse
import com.sfasm.data.remote.response.NewCustomerResponse
import com.sfasm.data.remote.response.NewCustomersResponse
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.utils.Constant.PK_SIZE
import com.sfasm.utils.SessionManager
import retrofit2.Response

class CustomerRepository {
    suspend fun getCustomerHome(context: Context): Response<BaseModel<HomeResponse>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CustomerApi.getApi()?.getCustomersHome(token)
    }
   suspend fun getCustomer(page:Int,context: Context): Response<BaseModel<CustomerResponse>>? {
       val token ="Bearer "+ SessionManager.getToken(context)
      return  CustomerApi.getApi()?.getCustomers(token,page,PK_SIZE)
    }
    suspend fun getNewCustomer(page:Int,context: Context): Response<BaseModel<NewCustomersResponse>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CustomerApi.getApi()?.getNewCustomers(token,page,PK_SIZE)
    }
    suspend fun getCateoryCustomer(context: Context): Response<BaseModel<MutableList<CustomerCategory>>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CustomerApi.getApi()?.getCategoryCustomers(token)
    }
    suspend fun getDetailCustomer(id:String,context: Context): Response<BaseModel<DetailCustomer>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CustomerApi.getApi()?.getDetailCustomer(token,id)
    }
    suspend fun getDetailNewCustomer(id:String,context: Context): Response<BaseModel<DetailCustomer>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CustomerApi.getApi()?.getDetailNewCustomer(token,id)
    }
    suspend fun searchCustomer(page:Int,context: Context,param:ProductRequest): Response<BaseModel<CustomerResponse>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CustomerApi.getApi()?.searchCustomers(token,param.name?:"",page,PK_SIZE)
    }
    suspend fun searchNewCustomer(page:Int,context: Context,param:ProductRequest): Response<BaseModel<CustomerResponse>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CustomerApi.getApi()?.searchNewCustomers(token,param.name?:"",page,PK_SIZE)
    }
    suspend fun addNewCustomer(context: Context,param:NewCustomerRequest): Response<BaseModel<NewCustomerResponse>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CustomerApi.getApi()?.addNewCustomer(token,param)
    }
    suspend fun filterNewCustomer(page:Int,context: Context,param:String): Response<BaseModel<NewCustomersResponse>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CustomerApi.getApi()?.filterNewCustomers(token,param,page,PK_SIZE)
    }
}