package com.sfasm.repository

import android.content.Context
import com.sfasm.base.BaseModel
import com.sfasm.data.remote.methods.CheckInApi
import com.sfasm.data.remote.methods.ProductApi
import com.sfasm.data.remote.request.CheckInRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.CheckIn
import com.sfasm.data.remote.response.CheckinResponse
import com.sfasm.data.remote.response.DetailCheckIn
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.utils.Constant.PK_SIZE
import com.sfasm.utils.SessionManager
import retrofit2.Response

class CheckInRepository {

   suspend fun getListCheckIn(page:Int,context: Context): Response<BaseModel<CheckinResponse>>? {
       val token ="Bearer "+ SessionManager.getToken(context)
      return  CheckInApi.getApi()?.getCheckIn(token,page,PK_SIZE)
    }
    suspend fun getDetailCheckIn(id:String,context: Context): Response<BaseModel<DetailCheckIn>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CheckInApi.getApi()?.getDetailCheckIn(token,id)
    }
    suspend fun saveCheckIn(param:CheckInRequest,id:String,context: Context): Response<BaseModel<CheckIn>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CheckInApi.getApi()?.saveCheckIn(token,param,id)
    }
    suspend fun searchProduct(page:Int,context: Context,param:ProductRequest): Response<BaseModel<CheckinResponse>>? {
        val token ="Bearer "+ SessionManager.getToken(context)
        return  CheckInApi.getApi()?.searchCheckIns(token,param.name?:"",page,PK_SIZE)
    }
}