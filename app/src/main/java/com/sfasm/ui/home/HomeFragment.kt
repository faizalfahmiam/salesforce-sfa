package com.sfasm.ui.home

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.sfasm.R
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.Customer
import com.sfasm.data.remote.response.CustomerHome
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.databinding.FragmentHomeBinding
import com.sfasm.databinding.FragmentProductBinding
import com.sfasm.ui.auth.LoginActivity
import com.sfasm.ui.customer.CustomerAdapter
import com.sfasm.ui.customer.CustomerClickListener
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.ui.visit.VisitCustomerActivity
import com.sfasm.utils.ConfirmationDialog
import com.sfasm.utils.SessionManager
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class HomeFragment: Fragment(), VisitCustomerClickListener<CustomerHome> {

    private lateinit var binding: FragmentHomeBinding
    private val viewModel by viewModels<HomeViewModel>()
    private lateinit var CustomerAdapter: VisitCustomerAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    fun refreshToken(data: LoginResponse?) {
        if (!data?.jwtToken.isNullOrEmpty()) {
            data?.jwtToken?.let { SessionManager.saveAuthToken(requireContext(), it) }
        }
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViewModel()
        viewModel.refreshToken(requireContext())
        val currentDateTime = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            LocalDateTime.now()
        } else {
            TODO("VERSION.SDK_INT < O")
        }
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        val formattedDateTime = currentDateTime.format(formatter)
    }

    private fun initViewModel() {
        initAdapter()
        viewModel.loginResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                   // showLoading()
                }

                is BaseResponse.Success -> {
                    //stopLoading()
                    refreshToken(it.data?.data)
                }

                is BaseResponse.Error -> {
                  //  processError(it.msg)
                }
                else -> {
                    //stopLoading()
                }
            }
        }
        viewModel.customerResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val datap = it.data?.data?.customerAssignment
                    datap?.let { prod ->
                        CustomerAdapter.setData(prod)
                    }
                    binding.rvCustomer.apply {
                        layoutManager = linearLayoutManager
                        adapter = CustomerAdapter
                    }
                    val totalsalsesDeliver =  it.data?.data?.totals?.totalOrderDeliver
                    val totalsalsesNotDeliver =  it.data?.data?.totals?.totalOrderNotDelicer
                    val totalsalsesVisit =  it.data?.data?.totals?.totalVisit
                    binding.tvTotalSales.text = totalsalsesDeliver.toString()
                    binding.tvTotalNotdeliver.text = totalsalsesNotDeliver.toString()
                    binding.tvTotalVisit.text = totalsalsesVisit.toString()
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
    }
    fun showLoading() {
        binding.pbLoading.visibility = View.VISIBLE
    }
    fun initAdapter() {
        CustomerAdapter = VisitCustomerAdapter (this)
        linearLayoutManager = LinearLayoutManager(context)
    }
    fun stopLoading() {
        binding.pbLoading.visibility = View.GONE
    }

    override fun onItemClick(position: Int, item: CustomerHome) {
//        val dialog = ConfirmationDialog(
//            context = requireContext(),
//            title = "Apakah Anda yakin akan kunjungan?",
//            onYesClicked = {
//                // Aksi jika tombol "Ya" ditekan
//                val intent = Intent(requireContext(), VisitCustomerActivity::class.java)
//                intent.putExtra("brandid", item.systemid)
//                startActivity(intent)
//            },
//            onNoClicked = {
//                // Aksi jika tombol "Tidak" ditekan
//            }
//        )
//        dialog.show()
        val intent = Intent(requireContext(), VisitCustomerActivity::class.java)
        intent.putExtra("brandid", item.systemid)
        startActivity(intent)
    }

    override fun onResume() {
        super.onResume()
        CustomerAdapter.clearData()
        viewModel.getCustomers(requireContext())
    }
}