package com.sfasm.ui.visit

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.CheckIn
import com.sfasm.data.remote.response.Customer
import com.sfasm.databinding.FragmentScanqrBinding
import com.sfasm.ui.home.HomeViewModel
import com.sfasm.ui.home.VisitCustomerAdapter
import com.sfasm.utils.ConfirmationDialog

class VisitFragment : Fragment() ,VisitClickListener<CheckIn>{

    private lateinit var binding: FragmentScanqrBinding

    private val viewModel by viewModels<VisitViewModel>()
    private lateinit var VisitAdapter: VisitAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentScanqrBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViewModel()
        viewModel.getListCheckIn(1,requireContext())
    }

    private fun initViewModel() {
        initAdapter()
        viewModel.checkInResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val datap = it.data?.data?.content
                    datap?.let { prod ->
                        VisitAdapter.setData(prod)
                    }
                    binding.rvList.apply {
                        layoutManager = linearLayoutManager
                        adapter = VisitAdapter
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
    }
    fun showLoading() {
        binding.pbLoading.visibility = View.VISIBLE
    }
    fun initAdapter() {
        VisitAdapter = VisitAdapter (this)
        linearLayoutManager = LinearLayoutManager(context)
    }
    fun stopLoading() {
        binding.pbLoading.visibility = View.GONE
    }

    override fun onItemClick(position: Int, item: CheckIn) {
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