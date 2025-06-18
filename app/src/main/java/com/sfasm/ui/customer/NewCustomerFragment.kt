package com.sfasm.ui.customer

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.SearchView
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sfasm.R
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.Customer
import com.sfasm.data.remote.response.Product
import com.sfasm.databinding.FragmentCustomerBinding
import com.sfasm.databinding.FragmentCustomerNewBinding
import com.sfasm.databinding.FragmentProductBinding
import com.sfasm.databinding.FragmentScanqrBinding
import com.sfasm.ui.home.HomeActivity
import com.sfasm.ui.product.ProductAdapter
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.utils.EndlessRecyclerViewScrollListener

class NewCustomerFragment : Fragment(),CustomerClickListener<Customer>  {

    private val viewModel by viewModels<CustomerViewModel>()
    private lateinit var binding: FragmentCustomerNewBinding
    private lateinit var CustomerAdapter: CustomerAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    private var datas = ArrayList<Product>()
    var isSearch = false
    var keyword=""
    var pageHome = 1
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCustomerNewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViewModel()
    }

    private fun initViewModel() {
        initAdapter()
        // Data for the Spinner
        val items = listOf("PILIH STATUS","APPROVED", "NOT APPROVED", "CANCELLED")
        val sadapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, items)
        sadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spFilter.adapter = sadapter
        val status= binding.spFilter.selectedItemPosition
        viewModel.NewCustomerResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val datap = it.data?.data?.content
                    datap?.let { prod ->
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
        viewModel.getNewCustomers(pageHome,requireContext())
        binding.svSearch.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String): Boolean {
                val searchText = query
                if(query.isNotEmpty()){
                    isSearch=true
                    pageHome=1
                    keyword = searchText
                    viewModel.searchNewCustomer(searchText,requireContext(),pageHome)
                }else{
                    isSearch=false
                }
                return false
            }

            override fun onQueryTextChange(newText: String): Boolean {
                // Update suggestions or perform filtering based on the new text
                return true
            }
        })
        binding.rvList.addOnScrollListener(object : EndlessRecyclerViewScrollListener(linearLayoutManager) {

            override fun onLoadMore(page: Int, totalItemsCount: Int, view: RecyclerView?) {
                if(!isSearch){
                    viewModel.getNewCustomers(pageHome+1, requireContext())
                }else{
                    pageHome=1
                    viewModel.searchNewCustomer(keyword,requireContext(),pageHome)
                }
            }
        })
        binding.btnAdd.setOnClickListener {
            val intent = Intent(requireContext(), AddCustomerActivity::class.java)
            startActivity(intent)
        }

    }
    fun showLoading() {
        binding.pbLoading.visibility = View.VISIBLE
    }

    fun stopLoading() {
        binding.pbLoading.visibility = View.GONE
    }
    fun initAdapter() {
        CustomerAdapter = CustomerAdapter (this,2)
        linearLayoutManager = LinearLayoutManager(context)
    }

    override fun onItemClick(position: Int, item: Customer) {
        val intent = Intent(requireContext(), DetailCustomerActivity::class.java)
        intent.putExtra("brandid", item.systemid)
        intent.putExtra("status", "2")
        startActivity(intent)
    }

    override fun onItemLongClick(position: Int, item: Customer) {
        TODO("Not yet implemented")
    }

    override fun onResume() {
        super.onResume()
        viewModel.getNewCustomers(pageHome,requireContext())
    }
}