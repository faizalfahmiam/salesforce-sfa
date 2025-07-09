package com.sfasm.ui.salesorder

import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.databinding.ActivityAddOrderBinding
import com.sfasm.databinding.ActivityCartBinding
import com.sfasm.databinding.ActivityDetailOrderBinding
import com.sfasm.databinding.ActivityDetailProductBinding
import com.sfasm.ui.home.HomeActivity
import com.sfasm.ui.product.ProductViewModel
import com.sfasm.ui.salesorder.dialog.TypeSelectorDialog
import com.sfasm.utils.LoadingDialog
import com.sfasm.utils.SessionManager
import java.text.NumberFormat
import java.util.Locale

class DetailOrderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailOrderBinding
    private val viewModel by viewModels<SalesOrderViewModel>()
    private lateinit var itemAdapter: ItemAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    var idSalesQuote=""
    val loadingdialog: LoadingDialog = LoadingDialog(this@DetailOrderActivity)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailOrderBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        idSalesQuote = intent.getStringExtra("id")!!
        viewModel.getDetailSalesQuote(idSalesQuote?:"",this)
        binding.btnBack.setOnClickListener {
            onBackPressed()
        }
        initViewModel()
    }
    private fun initViewModel() {
        initAdapter()
        viewModel.salesQuoteDetailResult.observe(this) {d->
            when (d) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val data = d.data?.data
                    var total = 0
                    binding.etNoOrder.setText(data?.docNo)
                    binding.etCustomerName.setText(data?.customerName)
                    binding.tvOrderStatus.setText(data?.statusMemo)
                    binding.etMemo.setText(data?.actionAt)
                    binding.etNoOrder.setText(data?.docNo)
                    binding.tvGrandTotal.setText(rupiah(data?.grandTotal?.toDouble()))
                    data?.items.let { prod ->
                       for(i in prod!!.indices){
                           total=total.plus(prod[i].total!!)
                       }
                        itemAdapter.setData(prod)
                    }
                    binding.tvSubtotal.setText(rupiah(total.toDouble()))
                    binding.rvProductList.apply {
                        layoutManager = linearLayoutManager
                        adapter = itemAdapter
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
    }
    fun initAdapter() {
        itemAdapter = ItemAdapter ()
        linearLayoutManager = LinearLayoutManager(this)
    }
    fun showLoading() {
        loadingdialog.startLoadingdialog()
    }

    fun stopLoading() {
        loadingdialog.dismissdialog()
    }
    fun rupiah(number: Double?): String{
        val localeID =  Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        return numberFormat.format(number).toString()
    }
}
