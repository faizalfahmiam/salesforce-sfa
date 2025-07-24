package com.sfasm.ui.customer

import android.app.Application
import android.content.Context
import androidx.lifecycle.*
import com.sfasm.base.BaseModel
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.request.ProductRequest
import com.sfasm.data.remote.request.SalesQuoteRequest
import com.sfasm.data.remote.response.CustomerCategory
import com.sfasm.data.remote.response.CustomerCategoryResponse
import com.sfasm.data.remote.response.CustomerResponse
import com.sfasm.data.remote.response.DetailCustomer
import com.sfasm.data.remote.response.DetailProduct
import com.sfasm.data.remote.response.NewCustomerResponse
import com.sfasm.data.remote.response.NewCustomersResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.ProductResponse
import com.sfasm.data.remote.response.SalesQuote
import com.sfasm.repository.CustomerRepository
import com.sfasm.repository.ProductRepository
import com.sfasm.repository.SalesQuoteRepository
import kotlinx.coroutines.launch

class CustomerViewModel(application: Application) : AndroidViewModel(application) {

    private val customerRepo = CustomerRepository()
    private val salesRepo = SalesQuoteRepository()
    val customerResult: MutableLiveData<BaseResponse<BaseModel<CustomerResponse>>> = MutableLiveData()
    val DetailCustomerResult: MutableLiveData<BaseResponse<BaseModel<DetailCustomer>>> = MutableLiveData()
    val messageResult: MutableLiveData<BaseResponse<BaseModel<NewCustomerResponse>>> = MutableLiveData()
    val customerCategory: MutableLiveData<BaseResponse<BaseModel<MutableList<CustomerCategory>>>> = MutableLiveData()
    val NewCustomerResult: MutableLiveData<BaseResponse<BaseModel<NewCustomersResponse>>> = MutableLiveData()
    val DetailNewCustomerResult: MutableLiveData<BaseResponse<BaseModel<DetailCustomer>>> = MutableLiveData()
    val SalesQouteResult: MutableLiveData<BaseResponse<BaseModel<SalesQuote>>> = MutableLiveData()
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
    fun getNewCustomers(page:Int,context: Context) {
        NewCustomerResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = customerRepo.getNewCustomer(page,context)
                if (response?.code() == 200) {
                    NewCustomerResult.value = BaseResponse.Success(response.body())
                } else {
                    NewCustomerResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                NewCustomerResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun getCategoryCustomers(context: Context) {
        customerCategory.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = customerRepo.getCateoryCustomer(context)
                if (response?.code() == 200) {
                    customerCategory.value = BaseResponse.Success(response.body())
                } else {
                    customerCategory.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                customerCategory.value = BaseResponse.Error(ex.message)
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
    fun getDetailNewCustomer(id:String,context: Context) {
        DetailNewCustomerResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = customerRepo.getDetailNewCustomer(id,context)
                if (response?.code() == 200) {
                    DetailNewCustomerResult.value = BaseResponse.Success(response.body())
                } else {
                    DetailNewCustomerResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                DetailNewCustomerResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun searchCustomer(key:String,context: Context,page: Int) {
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
    fun searchNewCustomer(key:String,context: Context,page: Int) {
        customerResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val param=ProductRequest(
                    name = key
                )
                val response = customerRepo.searchNewCustomer(page,context,param)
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
    fun filterNewCustomer(key:String,context: Context,page: Int) {
        NewCustomerResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = customerRepo.filterNewCustomer(page,context,key)
                if (response?.code() == 200) {
                    NewCustomerResult.value = BaseResponse.Success(response.body())
                } else {
                    NewCustomerResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                NewCustomerResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
    fun addNewCustomer(param:NewCustomerRequest,context: Context) {
        messageResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = customerRepo.addNewCustomer(context,param)
                if (response?.code() == 201) {
                    messageResult.value = BaseResponse.Success(response.body())
                } else {
                    messageResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                messageResult.value = BaseResponse.Error(ex.message)
            }
        }
    }  fun createSalesQuote(param:SalesQuoteRequest,context: Context) {
        SalesQouteResult.value = BaseResponse.Loading()
        viewModelScope.launch {
            try {
                val response = salesRepo.createSalesQuote(context,param)
                if (response?.code() == 201) {
                    SalesQouteResult.value = BaseResponse.Success(response.body())
                } else {
                    SalesQouteResult.value = BaseResponse.Error(response?.message())
                }

            } catch (ex: Exception) {
                SalesQouteResult.value = BaseResponse.Error(ex.message)
            }
        }
    }
}