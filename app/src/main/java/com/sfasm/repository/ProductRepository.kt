package com.sfasm.repository

import android.content.Context
import com.sfasm.base.BaseModel
import com.sfasm.data.remote.methods.ProductApi
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.utils.Constant.PK_SIZE
import com.sfasm.utils.SessionManager
import retrofit2.Response

class ProductRepository {

   suspend fun getProducts(page:Int,context: Context): Response<BaseModel<ProductResponse>>? {
       val token ="Bearer "+ SessionManager.getToken(context)
      return  ProductApi.getApi()?.getProducts(token,page,PK_SIZE)
    }
    suspend fun getDetailProduct(id:String,context: Context): Response<BaseModel<DetailProduct>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  ProductApi.getApi()?.getDetailProduct(token,id)
    }
    suspend fun searchProduct(page:Int,context: Context,param:ProductRequest): Response<BaseModel<ProductResponse>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  ProductApi.getApi()?.searchProducts(token,param.name?:"",page,PK_SIZE)
    }
}