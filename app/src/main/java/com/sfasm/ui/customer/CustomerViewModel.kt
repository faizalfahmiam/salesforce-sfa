package com.sfasm.ui.customer

import android.app.Application
import android.content.Context
import androidx.lifecycle.*
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.response.CustomerResponse
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.repository.CustomerRepository
import com.sfasm.repository.ProductRepository
import kotlinx.coroutines.launch

class CustomerViewModel(application: Application) : AndroidViewModel(application) {

    private val customerRepo = CustomerRepository()
    val customerResult: MutableLiveData<BaseResponse<CustomerResponse>> = MutableLiveData()
    val DetailCustomerResult: MutableLiveData<BaseResponse<DetailProduct>> = MutableLiveData()

    fun getCustomers(page:Int,context: Context) {
        customerResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = customerRepo.getCustomer(page,context)
                if (response?.code() == 200) {
                    customerResult.value = BaseResponse.Success(response.body())
                } else {
                    customerResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                customerResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun getDetailCustomer(id:String,context: Context) {
        DetailCustomerResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = customerRepo.getDetailCustomer(id,context)
                if (response?.code() == 200) {
                    DetailCustomerResult.value = BaseResponse.Success(response.body())
                } else {
                    DetailCustomerResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                DetailCustomerResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun searchProduct(key:String,context: Context,page: Int) {
        customerResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val param=ProductRequest(
                    name = key
                )
                val response = customerRepo.searchCustomer(page,context,param)
                if (response?.code() == 200) {
                    customerResult.value = BaseResponse.Success(response.body())
                } else {
                    customerResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                customerResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
}