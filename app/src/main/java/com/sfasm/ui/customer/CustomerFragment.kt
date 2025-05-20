package com.sfasm.ui.customer

import android.os.Bundle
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
import com.sfasm.data.remote.response.Product
import com.sfasm.databinding.FragmentCustomerBinding
import com.sfasm.databinding.FragmentListCustomerBinding
import com.sfasm.databinding.FragmentProductBinding
import com.sfasm.databinding.FragmentScanqrBinding
import com.sfasm.ui.product.ProductAdapter
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.utils.EndlessRecyclerViewScrollListener

class CustomerFragment : Fragment() {

    private val viewModel by viewModels<CustomerViewModel>()
    private lateinit var binding: FragmentListCustomerBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentListCustomerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViewModel()
    }

    private fun initViewModel() {
        val adapter = ViewPagerAdapter(childFragmentManager)
        adapter.addFragment(MainCustomerFragment(), "Main Customer")
        adapter.addFragment(NewCustomerFragment(), "New Customer")
        binding.viewPager.adapter = adapter
        binding.tabs.setupWithViewPager( binding.viewPager)
    }

}