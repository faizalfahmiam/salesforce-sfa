package com.sfasm.ui.visit

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.sfasm.databinding.ActivityCartBinding
import com.sfasm.databinding.ActivityVisitCustomerBinding
import com.sfasm.ui.product.ProductViewModel

class VisitCustomerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVisitCustomerBinding
    private val viewModel by viewModels<ProductViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVisitCustomerBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        binding.btnBack.setOnClickListener {
            onBackPressed()
        }
        binding.btnSaveVisit.setOnClickListener {
            onBackPressed()
        }
    }

}
