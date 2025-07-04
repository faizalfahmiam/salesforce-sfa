package com.sfasm.ui.salesorder

import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.databinding.ActivityAddOrderBinding
import com.sfasm.databinding.ActivityCartBinding
import com.sfasm.databinding.ActivityDetailOrderBinding
import com.sfasm.databinding.ActivityDetailProductBinding
import com.sfasm.ui.home.HomeActivity
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.ui.salesorder.dialog.TypeSelectorDialog
import com.sfasm.utils.SessionManager

class DetailOrderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailOrderBinding
    private val viewModel by viewModels<ProductViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailOrderBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        binding.btnBack.setOnClickListener {
            onBackPressed()
        }
    }

}
