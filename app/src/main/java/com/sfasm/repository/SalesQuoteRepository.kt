package com.sfasm.repository

import android.content.Context
import com.sfasm.base.BaseModel
import com.sfasm.data.remote.methods.CartApi
import com.sfasm.data.remote.methods.CheckInApi
import com.sfasm.data.remote.methods.CustomerApi
import com.sfasm.data.remote.methods.ProductApi
import com.sfasm.data.remote.methods.SalesQuoteApi
import com.sfasm.data.remote.request.CartRequest
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.request.SalesQuoteRequest
import com.sfasm.data.remote.request.SalsesQuotVoid
import com.sfasm.data.remote.request.qtyCartRequest
import com.sfasm.data.remote.response.Cart
import com.sfasm.data.remote.response.CheckIn
import com.sfasm.data.remote.response.CheckinResponse
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.NewCustomerResponse
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.data.remote.response.SalesQuote
import com.sfasm.data.remote.response.SalesQuoteResponse
import com.sfasm.utils.Constant.PK_SIZE
import com.sfasm.utils.SessionManager
import retrofit2.Response

class SalesQuoteRepository {

   suspend fun getSalesQuotes(page:Int,context: Context): Response<BaseModel<SalesQuoteResponse>>? {
       val token ="Bearer "+ SessionManager.getToken(context)
      return  SalesQuoteApi.getApi()?.getSalesQuote(token,page,PK_SIZE)
    }
    suspend fun searchSalesQuotes(page:Int,context: Context): Response<BaseModel<SalesQuoteResponse>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  SalesQuoteApi.getApi()?.searchSalesQuote(token,page,PK_SIZE)
    }
    suspend fun createSalesQuote(context: Context,param: SalesQuoteRequest): Response<BaseModel<SalesQuote>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  SalesQuoteApi.getApi()?.createSalesQuote(token,param)
    }
    suspend fun getDetailSalsesQuote(context: Context,id: String): Response<BaseModel<SalesQuote>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  SalesQuoteApi.getApi()?.detailSalesQuote(token,id)
    }
    suspend fun updateSalesQuote(context: Context,id: String,param:SalesQuoteRequest): Response<BaseModel<SalesQuote>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  SalesQuoteApi.getApi()?.updateSalesQuote(token,id,param)
    }
    suspend fun updateSalesQuoteVoid(context: Context,id: String,param: SalsesQuotVoid): Response<BaseModel<SalesQuote>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  SalesQuoteApi.getApi()?.updateSalesQuoteVoid(token,id,param)
    }
}