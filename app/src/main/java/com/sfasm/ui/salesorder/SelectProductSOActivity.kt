package com.sfasm.ui.salesorder

import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.SearchView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.databinding.ActivityAddOrderBinding
import com.sfasm.databinding.ActivityCartBinding
import com.sfasm.databinding.ActivityDetailProductBinding
import com.sfasm.databinding.ActivitySelectProductSoBinding
import com.sfasm.databinding.FragmentProductBinding
import com.sfasm.ui.home.HomeActivity
import com.sfasm.ui.product.ProductAdapter
import com.sfasm.ui.product.ProductClickListener
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.ui.salesorder.dialog.TypeSelectorDialog
import com.sfasm.utils.EndlessRecyclerViewScrollListener
import com.sfasm.utils.SessionManager

class SelectProductSOActivity : AppCompatActivity(), ProductClickListener<Product> {

    private lateinit var binding: ActivitySelectProductSoBinding
    private val viewModel by viewModels<ProductViewModel>()
    private lateinit var ProductAdapter: ProductAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    private var datas = ArrayList<Product>()
    var isSearch = false
    var keyword=""
    var page = 1
    lateinit var dataProduct :MutableList<Product>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySelectProductSoBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        initViewModel()
    }

    private fun initViewModel() {
        initAdapter()
        viewModel.productsResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val datap = it.data?.data
                    datap?.data.let { prod ->
                        if (prod != null) {
                            datas.addAll(prod)
                        }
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
        viewModel.getProductItems(1,this)
        binding.rvList.addOnScrollListener(object : EndlessRecyclerViewScrollListener(linearLayoutManager) {
            override fun onScrolled(view: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(view, dx, dy)
            }

            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
            }

            override fun onLoadMore(page: Int, totalItemsCount: Int, view: RecyclerView?) {
                if(!isSearch){
                    viewModel.getProductItems(page+1, this@SelectProductSOActivity)
                }else{
                    viewModel.searchProduct(keyword,this@SelectProductSOActivity,page)
                }
            }
        })
        binding.svSearch.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String): Boolean {
                // Handle the query submission
                val searchText = query
                if(query.isNotEmpty()){
                    isSearch=true
                    page=1
                    keyword = searchText
                    viewModel.searchProduct(searchText,this@SelectProductSOActivity,page)
                }else{
                    isSearch=false
                }
                // Perform search or other actions with the search text
                return false
            }

            override fun onQueryTextChange(newText: String): Boolean {
                // Update suggestions or perform filtering based on the new text
                return true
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
        ProductAdapter = ProductAdapter (this)
        linearLayoutManager = LinearLayoutManager(this)
    }

    override fun onItemClick(position: Int, item: Product) {

    }
}
