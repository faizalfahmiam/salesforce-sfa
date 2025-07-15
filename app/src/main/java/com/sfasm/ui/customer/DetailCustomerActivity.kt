package com.sfasm.ui.customer

import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContentProviderCompat.requireContext
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.databinding.ActivityDetailCustomerBinding
import com.sfasm.databinding.ActivityDetailProductBinding
import com.sfasm.ui.cart.CartActivity
import com.sfasm.ui.home.HomeActivity
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.ui.salesorder.AddOrderActivity
import com.sfasm.ui.salesorder.InputProductSoActivity
import com.sfasm.ui.visit.VisitCustomerActivity
import com.sfasm.utils.ConfirmationDialog
import com.sfasm.utils.ConfirmationDialogVisit
import com.sfasm.utils.SessionManager
import java.text.NumberFormat
import java.util.Locale

class DetailCustomerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailCustomerBinding
    private val viewModel by viewModels<CustomerViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailCustomerBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        binding.btnBack.setOnClickListener {
            onBackPressed()
        }
        viewModel.DetailCustomerResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val data = it.data?.data
                    binding.tvCustomerName.text = data?.name
                    binding.tvCustomerAddress.text = data?.address
                    binding.tvCustomerCredit.text = rupiah(data?.creditUsed?.toDouble())+"/"+rupiah(data?.creditLimit?.toDouble())
                   // processLogin(it.data)
                }

                is BaseResponse.Error -> {
                    processError(it.msg)
                }
                else -> {
                    stopLoading()
                }
            }
        }
        viewModel.DetailNewCustomerResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val data = it.data?.data
                    binding.tvCustomerName.text = data?.name
                    binding.tvCustomerAddress.text = data?.address
                    binding.tvCustomerStatusLabel.visibility = View.VISIBLE
                    binding.tvCustomerStatus.visibility = View.VISIBLE
                    binding.tvCustomerStatus.text = data?.statusApprovalMemo
                    binding.tvCustomerCredit.text = rupiah(data?.creditUsed?.toDouble())+"/"+rupiah(data?.creditLimit?.toDouble())
                    // processLogin(it.data)
                }

                is BaseResponse.Error -> {
                    processError(it.msg)
                }
                else -> {
                    stopLoading()
                }
            }
        }
        val intent = intent
        val brandid = intent.getStringExtra("brandid")
        val statusconsumen = intent.getStringExtra("status")
        Log.e("brandId=","$brandid")
        if(statusconsumen=="1"){
            viewModel.getDetailCustomer(brandid ?: "0", this)
        }else{
            viewModel.getDetailNewCustomer(brandid ?: "0", this)
        }
        binding.btnSaveVisit.setOnClickListener {
            val dialog = ConfirmationDialogVisit(
                context = this,
                title = "Ambil Foto Selfie anda?",
                onYesClicked = {
                    Toast.makeText(this, "Kunjungan disimpan", Toast.LENGTH_SHORT).show()
                },
                onNoClicked = {

                }
            )
            dialog.show()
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

    fun rupiah(number: Double?): String{
        val localeID =  Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        return numberFormat.format(number).toString()
    }

}
