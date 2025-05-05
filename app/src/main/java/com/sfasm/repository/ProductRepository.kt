package com.sfasm.repository

import android.content.Context
import android.util.Log
import com.sfasm.data.remote.methods.UserApi
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.data.remote.methods.ProductApi
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.utils.Constant
import com.sfasm.utils.SessionManager
import retrofit2.Response

class ProductRepository {

   suspend fun getProducts(page:Int,context: Context): Response<ProductResponse>? {
       val token ="Bearer "+ SessionManager.getToken(context)
      return  ProductApi.getApi()?.getProducts(token,page,15)
    }
    suspend fun getDetailProduct(id:String,context: Context): Response<DetailProduct>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  ProductApi.getApi()?.getDetailProduct(token,id)
    }
    suspend fun searchProduct(page:Int,context: Context,param:ProductRequest): Response<ProductResponse>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  ProductApi.getApi()?.searchProducts(token,param.name?:"",page,15)
    }
}