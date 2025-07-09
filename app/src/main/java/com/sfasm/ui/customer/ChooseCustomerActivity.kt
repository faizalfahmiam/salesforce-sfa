package com.sfasm.ui.customer

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.SearchView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.request.SalesQuoteRequest
import com.sfasm.data.remote.response.Cart
import com.sfasm.data.remote.response.Customer
import com.sfasm.data.remote.response.Product
import com.sfasm.databinding.ActivityChooseCustomerBinding
import com.sfasm.utils.EndlessRecyclerViewScrollListener
import org.json.JSONException
import org.json.JSONObject


class ChooseCustomerActivity : AppCompatActivity() ,CustomerClickListener<Customer>{

    private lateinit var binding: ActivityChooseCustomerBinding
    private val viewModel by viewModels<CustomerViewModel>()
    private lateinit var CustomerAdapter: CustomerAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    private var datas = ArrayList<Product>()
    var isSearch = false
    var keyword=""
    var pageHome = 1
    lateinit var param : SalesQuoteRequest
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChooseCustomerBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        val data = intent.getStringExtra("data")
        val gson = Gson()
        param = gson.fromJson(data, SalesQuoteRequest::class.java)
        Log.e("datacart","$param")
        initViewModel()
        binding.btnBack.setOnClickListener {
            onBackPressed()
        }
    }

    private fun initViewModel() {
        initAdapter()
        viewModel.customerResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val datap = it.data?.data
                    datap?.data.let { prod ->
                        CustomerAdapter.setData(prod)
                    }
                    binding.rvList.apply {
                        layoutManager = linearLayoutManager
                        adapter = CustomerAdapter
                    }
                    stopLoading()
                }

                is BaseResponse.Error -> {
                    stopLoading()
                }
                else -> {
                    stopLoading()
                }
            }
        }
        viewModel.SalesQouteResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    Toast.makeText(this, it.data?.message, Toast.LENGTH_SHORT).show()
                    finish()
                }

                is BaseResponse.Error -> {
                    stopLoading()
                }
                else -> {
                    stopLoading()
                }
            }
        }
        viewModel.getCustomers(pageHome,this)
        binding.svSearch.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String): Boolean {
                val searchText = query
                if(query.isNotEmpty()){
                    isSearch=true
                    pageHome=1
                    keyword = searchText
                    CustomerAdapter.clearData()
                    viewModel.searchCustomer(searchText,this@ChooseCustomerActivity,pageHome)
                }else{
                    isSearch=false
                    pageHome=1
                    CustomerAdapter.clearData()
                    viewModel.getCustomers(pageHome,this@ChooseCustomerActivity)
                }
                return false
            }

            override fun onQueryTextChange(newText: String): Boolean {
                // Update suggestions or perform filtering based on the new text
                if(newText.isEmpty()&&isSearch){
                    isSearch=false
                    pageHome=1
                    viewModel.getCustomers(pageHome,this@ChooseCustomerActivity)
                }
                return true
            }
        })
        binding.rvList.addOnScrollListener(object : EndlessRecyclerViewScrollListener(linearLayoutManager) {
            override fun onScrolled(view: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(view, dx, dy)
            }

            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
            }

            override fun onLoadMore(page: Int, totalItemsCount: Int, view: RecyclerView?) {
                if(!isSearch){
                    viewModel.getCustomers(pageHome+1, this@ChooseCustomerActivity)
                }else{
                    viewModel.searchCustomer(keyword,this@ChooseCustomerActivity,pageHome+1)
                }
            }
        })
    }
    fun showLoading() {
        binding.pbLoading.visibility = View.VISIBLE
    }

    fun stopLoading() {
        binding.pbLoading.visibility = View.GONE
    }
    fun initAdapter() {
        CustomerAdapter = CustomerAdapter (this@ChooseCustomerActivity,1)
        linearLayoutManager = LinearLayoutManager(this@ChooseCustomerActivity)
    }

    override fun onResume() {
        super.onResume()
    }

    override fun onItemClick(position: Int, item: Customer) {
        param.customerId = item.systemid
        viewModel.createSalesQuote(param,this)
    }

    override fun onItemLongClick(position: Int, item: Customer) {
        TODO("Not yet implemented")
    }

}
