package com.sfasm.ui.salesorder

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.Customer
import com.sfasm.data.remote.response.SalesQuote
import com.sfasm.databinding.FragmentSalesOrderBinding
import com.sfasm.ui.visit.VisitCustomerActivity
import com.sfasm.utils.ConfirmationDialog

class SalesOrderFragment : Fragment(),SalesOrderClickListener<SalesQuote> {

    private lateinit var binding: FragmentSalesOrderBinding
    private val viewModel by viewModels<SalesOrderViewModel>()
    private lateinit var salesOrderAdapter: SalesOrderAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSalesOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViewModel()

    }

    private fun initViewModel() {
        initAdapter()
        viewModel.salesQuoteResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val datap = it.data?.data
                    datap?.SalesQuotes.let { prod ->
                        salesOrderAdapter.setData(prod)
                    }
                    binding.rvList.apply {
                        layoutManager = linearLayoutManager
                        adapter = salesOrderAdapter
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
        binding.btnAdd.setOnClickListener {
            val intent = Intent(requireContext(), AddOrderActivity::class.java)
            startActivity(intent)
        }
    }
    fun showLoading() {
        binding.pbLoading.visibility = View.VISIBLE
    }
    fun initAdapter() {
        salesOrderAdapter = SalesOrderAdapter (this)
        linearLayoutManager = LinearLayoutManager(context)
    }
    fun stopLoading() {
        binding.pbLoading.visibility = View.GONE
    }

    override fun onItemClick(position: Int, item: SalesQuote) {
        val intent = Intent(requireContext(), DetailOrderActivity::class.java)
        intent.putExtra("id",item.systemid)
        startActivity(intent)
    }

    override fun onResume() {
        super.onResume()
        salesOrderAdapter.clearData()
        viewModel.getSalesQuote(1,requireContext())
    }
}