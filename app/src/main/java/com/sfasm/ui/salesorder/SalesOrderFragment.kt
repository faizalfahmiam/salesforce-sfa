package com.sfasm.ui.salesorder

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.sfasm.R
import com.sfasm.databinding.FragmentHomeBinding
import com.sfasm.databinding.FragmentSalesOrderBinding

class SalesOrderFragment : Fragment() {

    private lateinit var binding: FragmentSalesOrderBinding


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

    }

}