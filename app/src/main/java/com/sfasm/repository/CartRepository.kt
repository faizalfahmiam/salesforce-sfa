package com.sfasm.repository

import android.content.Context
import com.sfasm.base.BaseModel
import com.sfasm.data.remote.methods.CartApi
import com.sfasm.data.remote.methods.CheckInApi
import com.sfasm.data.remote.methods.CustomerApi
import com.sfasm.data.remote.methods.ProductApi
import com.sfasm.data.remote.request.CartRequest
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.request.qtyCartRequest
import com.sfasm.data.remote.response.Cart
import com.sfasm.data.remote.response.CheckIn
import com.sfasm.data.remote.response.CheckinResponse
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.NewCustomerResponse
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.utils.Constant.PK_SIZE
import com.sfasm.utils.SessionManager
import retrofit2.Response

class CartRepository {

   suspend fun getListCart(page:Int,context: Context): Response<BaseModel<MutableList<Cart>>>? {
       val token ="Bearer "+ SessionManager.getToken(context)
      return  CartApi.getApi()?.getCart(token,page,PK_SIZE)
    }
    suspend fun addCart(context: Context,param: CartRequest): Response<BaseModel<MutableList<Cart>>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CartApi.getApi()?.addCart(token,param)
    }
    suspend fun deleteCart(context: Context,id: String): Response<BaseModel<MutableList<Cart>>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CartApi.getApi()?.deleteCart(token,id)
    }
    suspend fun updateQtyCart(context: Context,id: String,param:qtyCartRequest): Response<BaseModel<MutableList<Cart>>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CartApi.getApi()?.updateQtyCart(token,id,param)
    }
}