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
import com.sfasm.databinding.ActivityDetailProductBinding
import com.sfasm.databinding.ActivityInputProductSoBinding
import com.sfasm.ui.home.HomeActivity
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.ui.salesorder.dialog.TypeSelectorDialog
import com.sfasm.utils.SessionManager

class InputProductSoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInputProductSoBinding
    private val viewModel by viewModels<ProductViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInputProductSoBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        binding.btnBack.setOnClickListener {
            onBackPressed()
        }
        binding.etMetric.setOnClickListener {
            val types = listOf("PCS", "DUS", "PACK")
            val dialog = TypeSelectorDialog(
                context = this,
                types = types
            ) { selectedType, value ->
                // Handle the selected type and value

                binding.etMetric.setText(value)
                Toast.makeText(this, "Type: $selectedType, Value: $value", Toast.LENGTH_SHORT).show()
            }
            dialog.show()
        }
        binding.etDiscount.setOnClickListener {
            val types = listOf("Percent(%)", "Cash")
            val dialog = TypeSelectorDialog(
                context = this,
                types = types
            ) { selectedType, value ->
                // Handle the selected type and value
                binding.etDiscount.setText(value)
                Toast.makeText(this, "Type: $selectedType, Value: $value", Toast.LENGTH_SHORT).show()
            }
            dialog.show()
        }
        binding.etPrice.setOnClickListener {
            val types = listOf("SO LK", "GROSIR LK", "SEMI GROSIR LK", "SO NON LK", "GROSIR NON LK", "SEMI GROSIR NON LK")
            val dialog = TypeSelectorDialog(
                context = this,
                types = types
            ) { selectedType, value ->
                // Handle the selected type and value
                binding.etPrice.setText(value)
                Toast.makeText(this, "Type: $selectedType, Value: $value", Toast.LENGTH_SHORT).show()
            }
            dialog.show()
        }
        binding.etTax.setOnClickListener {
            val types = listOf("PPN", "Type 2", "Type 3")
            val dialog = TypeSelectorDialog(
                context = this,
                types = types
            ) { selectedType, value ->
                binding.etTax.setText(value)
                // Handle the selected type and value
                Toast.makeText(this, "Type: $selectedType, Value: $value", Toast.LENGTH_SHORT).show()
            }
            dialog.show()
        }
        binding.etProduct.setOnClickListener {
            val intent = Intent(this, SelectProductSOActivity::class.java)
            startActivity(intent)
        }
    }
}
