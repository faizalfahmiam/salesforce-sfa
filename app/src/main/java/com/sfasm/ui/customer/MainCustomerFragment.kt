package com.sfasm.ui.customer

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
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
import com.sfasm.databinding.FragmentProductBinding
import com.sfasm.databinding.FragmentScanqrBinding
import com.sfasm.ui.product.ProductAdapter
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.ui.visit.VisitCustomerActivity
import com.sfasm.utils.ConfirmationDialog
import com.sfasm.utils.EndlessRecyclerViewScrollListener

class MainCustomerFragment : Fragment(),CustomerClickListener<Customer> {

    private val viewModel by viewModels<CustomerViewModel>()
    private lateinit var binding: FragmentCustomerBinding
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
        binding = FragmentCustomerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViewModel()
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
        viewModel.getCustomers(pageHome,requireContext())
        binding.svSearch.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String): Boolean {
                val searchText = query
                if(query.isNotEmpty()){
                    isSearch=true
                    pageHome=1
                    keyword = searchText
                    CustomerAdapter.clearData()
                    viewModel.searchCustomer(searchText,requireContext(),pageHome)
                }else{
                    isSearch=false
                    pageHome=1
                    CustomerAdapter.clearData()
                    viewModel.getCustomers(pageHome,requireContext())
                }
                return false
            }

            override fun onQueryTextChange(newText: String): Boolean {
                // Update suggestions or perform filtering based on the new text
                if(newText.isEmpty()&&isSearch){
                    isSearch=false
                    pageHome=1
                    viewModel.getCustomers(pageHome,requireContext())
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
                    viewModel.getCustomers(pageHome+1, requireContext())
                }else{
                    viewModel.searchCustomer(keyword,requireContext(),pageHome+1)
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
        CustomerAdapter = CustomerAdapter (this,1)
        linearLayoutManager = LinearLayoutManager(context)
    }

    override fun onItemClick(position: Int, item: Customer) {
//        val dialog = ConfirmationDialog(
//            context = requireContext(),
//            title = "Apakah Anda yakin akan kunjungan?",
//            onYesClicked = {
//                // Aksi jika tombol "Ya" ditekan
//                val intent = Intent(requireContext(), DetailCustomerActivity::class.java)
//                intent.putExtra("brandid", item.systemid)
//                startActivity(intent)
//            },
//            onNoClicked = {
//                // Aksi jika tombol "Tidak" ditekan
//            }
//        )
//        dialog.show()
        val intent = Intent(requireContext(), DetailCustomerActivity::class.java)
        intent.putExtra("brandid", item.systemid)
        intent.putExtra("status", "1")
        startActivity(intent)
    }

    override fun onItemLongClick(position: Int, item: Customer) {
        TODO("Not yet implemented")
    }
}