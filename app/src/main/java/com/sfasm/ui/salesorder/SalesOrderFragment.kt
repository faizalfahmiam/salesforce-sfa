package com.sfasm.ui.salesorder

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.sfasm.R
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.Customer
import com.sfasm.databinding.FragmentHomeBinding
import com.sfasm.databinding.FragmentSalesOrderBinding
import com.sfasm.ui.visit.VisitAdapter
import com.sfasm.ui.visit.VisitCustomerActivity
import com.sfasm.ui.visit.VisitViewModel
import com.sfasm.utils.ConfirmationDialog

class SalesOrderFragment : Fragment(),SalesOrderClickListener<Customer> {

    private lateinit var binding: FragmentSalesOrderBinding
    private val viewModel by viewModels<SalesOrderViewModel>()
    private lateinit var CustomerAdapter: SalesOrderAdapter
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
       // viewModel.getCustomers(1,requireContext())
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
        binding.btnAdd.setOnClickListener {
            val intent = Intent(requireContext(), AddOrderActivity::class.java)
            startActivity(intent)
        }
        binding.itemOrder.setOnClickListener {
            val intent = Intent(requireContext(), DetailOrderActivity::class.java)
            startActivity(intent)
        }
    }
    fun showLoading() {
        binding.pbLoading.visibility = View.VISIBLE
    }
    fun initAdapter() {
        CustomerAdapter = SalesOrderAdapter (this)
        linearLayoutManager = LinearLayoutManager(context)
    }
    fun stopLoading() {
        binding.pbLoading.visibility = View.GONE
    }

    override fun onItemClick(position: Int, item: Customer) {
        val dialog = ConfirmationDialog(
            context = requireContext(),
            title = "Apakah Anda yakin akan kunjungan?",
            onYesClicked = {
                // Aksi jika tombol "Ya" ditekan
                val intent = Intent(requireContext(), VisitCustomerActivity::class.java)
                intent.putExtra("brandid", item.systemid)
                startActivity(intent)
            },
            onNoClicked = {
                // Aksi jika tombol "Tidak" ditekan
            }
        )
        dialog.show()
    }
}