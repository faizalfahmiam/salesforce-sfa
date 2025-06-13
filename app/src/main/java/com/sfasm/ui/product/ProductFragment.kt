package com.sfasm.ui.product

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.Product
import com.sfasm.databinding.FragmentProductBinding
import com.sfasm.utils.EndlessRecyclerViewScrollListener

class ProductFragment : Fragment() {

    private val viewModel by viewModels<ProductViewModel>()
    private lateinit var binding: FragmentProductBinding
    private lateinit var ProductAdapter: ProductAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    private var datas = ArrayList<Product>()
    var isSearch = false
    var keyword=""
    var page = 1
    lateinit var dataProduct :MutableList<Product>
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProductBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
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
        viewModel.getProductItems(1,requireContext())
        binding.rvList.addOnScrollListener(object : EndlessRecyclerViewScrollListener(linearLayoutManager) {
            override fun onScrolled(view: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(view, dx, dy)
            }

            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
            }

            override fun onLoadMore(page: Int, totalItemsCount: Int, view: RecyclerView?) {
                if(!isSearch){
                    viewModel.getProductItems(page+1, requireContext())
                }else{
                    viewModel.searchProduct(keyword,requireContext(),page)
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
                    datas.clear()
                    ProductAdapter.clearData()
                    viewModel.searchProduct(searchText,requireContext(),page)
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
        binding.svSearch.setOnCloseListener {
            page = 1
            datas.clear()
            ProductAdapter.clearData()
            viewModel.getProductItems(page, requireContext())
            false
        }
    }
    fun showLoading() {
        binding.pbLoading.visibility = View.VISIBLE
    }

    fun stopLoading() {
        binding.pbLoading.visibility = View.GONE
    }
    fun initAdapter() {
        ProductAdapter = ProductAdapter ()
        linearLayoutManager = LinearLayoutManager(context)
    }
}