package com.sfasm.ui.scanqr

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.sfasm.R
import com.sfasm.databinding.FragmentSalesOrderBinding
import com.sfasm.databinding.FragmentScanqrBinding

class VisitFragment : Fragment() {

    private lateinit var binding: FragmentScanqrBinding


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
    }

    private fun initViewModel() {

    }
}