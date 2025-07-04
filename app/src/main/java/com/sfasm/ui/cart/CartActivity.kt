package com.sfasm.ui.cart

import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.SearchView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.Cart
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.databinding.ActivityCartBinding
import com.sfasm.databinding.ActivityDetailProductBinding
import com.sfasm.ui.home.HomeActivity
import com.sfasm.ui.product.ProductAdapter
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.ui.salesorder.AddOrderActivity
import com.sfasm.utils.EndlessRecyclerViewScrollListener
import com.sfasm.utils.SessionManager

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private val viewModel by viewModels<CartViewModel>()
    private var datas = ArrayList<Cart>()
    private lateinit var ProductAdapter: CartAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        initViewModel()
        binding.btnBack.setOnClickListener {
            onBackPressed()
        }
    }

    private fun initViewModel() {
        initAdapter()
        viewModel.cartResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val datap = it.data?.data
                    datap?.let { prod ->
                        datas.addAll(prod)
                        ProductAdapter.setData(datas)
                    }
                    binding.rvList.apply {
                        layoutManager = linearLayoutManager
                        adapter = ProductAdapter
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
        viewModel.getListChart(1,this)
//        binding.rvList.addOnScrollListener(object : EndlessRecyclerViewScrollListener(linearLayoutManager) {
//            override fun onScrolled(view: RecyclerView, dx: Int, dy: Int) {
//                super.onScrolled(view, dx, dy)
//            }
//
//            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
//                super.onScrollStateChanged(recyclerView, newState)
//            }
//
//            override fun onLoadMore(page: Int, totalItemsCount: Int, view: RecyclerView?) {
//                viewModel.getListChart(page+1, this@CartActivity)
//            }
//        })

    }
    fun showLoading() {
        binding.pbLoading.visibility = View.VISIBLE
    }

    fun stopLoading() {
        binding.pbLoading.visibility = View.GONE
    }
    fun initAdapter() {
        ProductAdapter = CartAdapter ()
        linearLayoutManager = LinearLayoutManager(this@CartActivity)
    }
}
