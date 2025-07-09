package com.sfasm.ui.salesorder

import android.app.Application
import android.content.Context
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import androidx.lifecycle.*
import com.sfasm.base.BaseModel
import com.sfasm.base.BaseResponse
import com.sfasm.data.api.request.LoginRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.CustomerResponse
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.data.remote.response.SalesQuote
import com.sfasm.data.remote.response.SalesQuoteResponse
import com.sfasm.repository.CustomerRepository
import com.sfasm.repository.ProductRepository
import com.sfasm.repository.SalesQuoteRepository
import com.sfasm.repository.UserRepository
import com.sfasm.ui.auth.LoginActivity
import com.sfasm.utils.SessionManager
import kotlinx.coroutines.launch
class SalesOrderViewModel(application: Application) : AndroidViewModel(application) {
    private val salesQuoteRepo = SalesQuoteRepository()
    val salesQuoteResult: MutableLiveData<BaseResponse<BaseModel<SalesQuoteResponse>>> = MutableLiveData()
    val salesQuoteDetailResult: MutableLiveData<BaseResponse<BaseModel<SalesQuote>>> = MutableLiveData()
    fun getSalesQuote(page:Int,context: Context) {
        salesQuoteResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = salesQuoteRepo.getSalesQuotes(page,context)
                if (response?.code() == 200) {
                    salesQuoteResult.value = BaseResponse.Success(response.body())
                } else {
                    salesQuoteResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                salesQuoteResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun getDetailSalesQuote(id:String,context: Context) {
        salesQuoteDetailResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = salesQuoteRepo.getDetailSalsesQuote(context,id)
                if (response?.code() == 200) {
                    salesQuoteDetailResult.value = BaseResponse.Success(response.body())
                } else {
                    salesQuoteDetailResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                salesQuoteDetailResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
}