package com.sfasm.ui.cart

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
import com.sfasm.databinding.ActivityCartBinding
import com.sfasm.databinding.ActivityDetailProductBinding
import com.sfasm.ui.home.HomeActivity
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.ui.salesorder.AddOrderActivity
import com.sfasm.utils.SessionManager

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private val viewModel by viewModels<ProductViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        binding.btnBack.setOnClickListener {
            onBackPressed()
        }
        binding.item.setOnClickListener {
            val intent = Intent(this, AddOrderActivity::class.java)
            startActivity(intent)
        }
    }

}
