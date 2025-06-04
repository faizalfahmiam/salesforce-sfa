package com.sfasm.ui.customer

import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.data.remote.response.NewCustomerResponse
import com.sfasm.databinding.ActivityAddCustomerBinding
import com.sfasm.databinding.ActivityDetailProductBinding
import com.sfasm.ui.home.HomeActivity
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.utils.SessionManager

class AddCustomerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCustomerBinding
    private val viewModel by viewModels<CustomerViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddCustomerBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        viewModel.messageResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    finish()
                    Toast.makeText(this, it.data.toString(), Toast.LENGTH_SHORT).show()
                }

                is BaseResponse.Error -> {
                    stopLoading()
                    finish()
                }
                else -> {
                    stopLoading()
                    finish()
                }
            }
        }
        binding.btnBack.setOnClickListener {
                onBackPressed()
            }
        binding.btnSaveCustomer.setOnClickListener {
            val name = binding.etCustomerName.text.toString().trim()
            val taxId = binding.etNpwp.text.toString().trim()
            val phone = binding.etContactPerson.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val checkIsExists = true
            if(name.isNotEmpty()&&phone.isNotEmpty()){
                val param = NewCustomerRequest(
                    name = name,
                    taxId = taxId,
                    phone = phone,
                    email = email,
                    checkIsExists = checkIsExists,
                    isVendor = "true",
                    isCustomer = "true"
                )

                viewModel.addNewCustomer(param,this)
            }
            else{
                Toast.makeText(this, "Nama dan Contact person harus di isi !", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun navigateToHome() {
        val intent = Intent(this, HomeActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        intent.addFlags(FLAG_ACTIVITY_NO_HISTORY)
        startActivity(intent)
    }
    fun showLoading() {
    //    binding.prgbar.visibility = View.VISIBLE
    }

    fun stopLoading() {
       // binding.prgbar.visibility = View.GONE
    }

    fun processLogin(data: LoginResponse?) {
        showToast("Success:" )
        if (!data?.jwtToken.isNullOrEmpty()) {
            data?.jwtToken?.let { SessionManager.saveAuthToken(this, it) }
            navigateToHome()
        }
    }

    fun processError(msg: String?) {
        showToast("Error:" + msg)
    }

    fun showToast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }


}
