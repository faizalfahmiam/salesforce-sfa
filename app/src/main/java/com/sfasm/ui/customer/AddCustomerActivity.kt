package com.sfasm.ui.customer

import R2.id.spinner
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.response.CustomerCategory
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.databinding.ActivityAddCustomerBinding
import com.sfasm.ui.home.HomeActivity
import com.sfasm.utils.SessionManager


class AddCustomerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCustomerBinding
    private val viewModel by viewModels<CustomerViewModel>()
    var dataCat= mutableListOf<CustomerCategory>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddCustomerBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        viewModel.customerCategory.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val dataCategory = it.data?.data
                    dataCategory?.data.let { prod ->
                        dataCat.addAll(prod!!)
                        val adapter = CustomerCategorySpinnerAdapter(this, dataCat)
                        binding.spCategory.adapter = adapter
                        // Handle item selection

                    }
                }

                is BaseResponse.Error -> {
                    stopLoading()
                }
                else -> {
                    stopLoading()
                }
            }
        }
        viewModel.messageResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    Toast.makeText(this, it.data.toString(), Toast.LENGTH_SHORT).show()
                    onBackPressed()
                }

                is BaseResponse.Error -> {
                    stopLoading()
                }
                else -> {
                    stopLoading()
                }
            }
        }
        viewModel.getCategoryCustomers(this)
        binding.btnBack.setOnClickListener {
                onBackPressed()
            }
        var idCategory=""
        binding.spCategory.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedItem = dataCat!![position]
                idCategory= selectedItem.systemid!!
                // Show a toast message with the selected item's name
                Toast.makeText(this@AddCustomerActivity, "Selected: ${selectedItem.name}", Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // Handle case when nothing is selected if needed
            }
        }
        binding.btnSaveCustomer.setOnClickListener {
            val name = binding.etCustomerName.text.toString().trim()
            val taxId = binding.etNpwp.text.toString().trim()
            val phone = binding.etContactPerson.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val street = binding.etAddress.text.toString().trim()
            if(name.isNotEmpty()&&phone.isNotEmpty()){
                val param = NewCustomerRequest(
                    name = name,
                    taxId = taxId,
                    phone = phone,
                    email = email,
                    isVendor = "true",
                    isCustomer = "true",
                    category_id=idCategory,
                    longitude=0.0,
                    latitude=0.0,
                    memo="",
                    street = street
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
