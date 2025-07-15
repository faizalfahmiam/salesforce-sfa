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
import com.sfasm.data.remote.request.CartRequest
import com.sfasm.data.remote.response.Product
import com.sfasm.databinding.FragmentProductBinding
import com.sfasm.ui.salesorder.dialog.TypeSelectorDialog
import com.sfasm.utils.EndlessRecyclerViewScrollListener

class ProductFragment : Fragment() , ProductClickListener<Product>{

    private val viewModel by viewModels<ProductViewModel>()
    private lateinit var binding: FragmentProductBinding
    private lateinit var ProductAdapter: ProductAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    private var datas = ArrayList<Product>()
    var isSearch = false
    var keyword=""
    var pageP = 1
    var selectedMetricId = "0"
    var selectedQty = 0
    private lateinit var selectedItem :Product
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
                            ProductAdapter.setData(datas)
                        }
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
        viewModel.messageResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    Toast.makeText(requireContext(), it.data?.message, Toast.LENGTH_SHORT).show()
                }

                is BaseResponse.Error -> {
                    stopLoading()
                }
                else -> {
                    stopLoading()
                }
            }
        }
        viewModel.DetailProductsResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val data = it.data?.data?.metricConversions
                    var types  = mutableListOf<String>()
                    var typesId = mutableListOf<String>()
                    if (data != null) {
                        for (i in data.indices)
                        {
                            typesId.add(data[i].systemid?:"0")
                            types.add(data[i].name?:"0")
                        }
                        if(data.isNotEmpty()){
                            val dialog = TypeSelectorMetricDialog(
                                context = requireContext(),
                                types = types
                            ) { selectedType,value ->
                                // Handle the selected type and value
                                selectedMetricId=typesId[types.indexOf(selectedType)]
                                selectedQty = value
                                val param = CartRequest(
                                    itemId = selectedItem.systemid,
                                    qty = selectedQty,
                                    metricId = selectedMetricId,
                                    price = 0
                                )
                                viewModel.addToCart(param,requireContext())
                            }
                            dialog.show()
                        }
                    }
                }

                is BaseResponse.Error -> {
                    stopLoading()
                }
                else -> {
                    stopLoading()
                }
            }
        }
        binding.rvList.addOnScrollListener(object : EndlessRecyclerViewScrollListener(linearLayoutManager) {
            override fun onScrolled(view: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(view, dx, dy)
            }

            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
            }

            override fun onLoadMore(page: Int, totalItemsCount: Int, view: RecyclerView?) {
                if(!isSearch){
                    viewModel.getProductItems(pageP+1, requireContext())
                }else{
                    viewModel.searchProduct(keyword,requireContext(),pageP)
                }
            }
        })
        binding.svSearch.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String): Boolean {
                // Handle the query submission
                val searchText = query
                if(query.isNotEmpty()){
                    isSearch=true
                    pageP=1
                    keyword = searchText
                    datas.clear()
                    ProductAdapter.clearData()
                    viewModel.searchProduct(searchText,requireContext(),pageP)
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
            pageP = 1
            datas.clear()
            ProductAdapter.clearData()
            viewModel.getProductItems(pageP, requireContext())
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
        ProductAdapter = ProductAdapter (this)
        linearLayoutManager = LinearLayoutManager(context)
    }

    override fun onItemClick(position: Int, item: Product) {
        selectedItem = item
        viewModel.getDetailProduct(item.systemid ?:"0",requireContext())
    }

    override fun onResume() {
        super.onResume()
        viewModel.getProductItems(pageP,requireContext())
    }
}