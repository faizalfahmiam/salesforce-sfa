package com.sfasm.ui.cart

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.request.Item
import com.sfasm.data.remote.request.SalesQuoteRequest
import com.sfasm.data.remote.request.qtyCartRequest
import com.sfasm.data.remote.response.Cart
import com.sfasm.databinding.ActivityCartBinding
import com.sfasm.ui.customer.ChooseCustomerActivity
import com.sfasm.ui.visit.VisitCustomerActivity
import com.sfasm.utils.ConfirmationDialog
import com.sfasm.utils.LoadingDialog


class CartActivity : AppCompatActivity(),CartListener<Cart> {

    private lateinit var binding: ActivityCartBinding
    private val viewModel by viewModels<CartViewModel>()
    private var datas = ArrayList<Cart>()
    private lateinit var CartAdapter: CartAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    val loadingdialog: LoadingDialog = LoadingDialog(this@CartActivity)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        initViewModel()
        binding.btnBack.setOnClickListener {
            onBackPressed()
        }
    }

    private fun initViewModel() {
        initAdapter()
        viewModel.cartResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val datap = it.data?.data
                    datap?.let { prod ->
                        datas.addAll(prod)
                        CartAdapter.setData(datas)
                        if(datas.isNotEmpty())  {
                            binding.cbAll.visibility = View.VISIBLE
                            binding.cvBottom.visibility = View.VISIBLE
                        }
                    }
                    binding.rvList.apply {
                        layoutManager = linearLayoutManager
                        adapter = CartAdapter
                    }
                    stopLoading()
                }

                is BaseResponse.Error -> {
                    stopLoading()
                }
                else -> {
                    stopLoading()
                }
            }
        }
        viewModel.deleteCartResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                }

                is BaseResponse.Success -> {
                }

                is BaseResponse.Error -> {
                    loadingdialog.dismissdialog()
                }
                else -> {
                    loadingdialog.dismissdialog()
                }
            }
        }
        viewModel.qtyCartResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    loadingdialog.startLoadingdialog()
                }

                is BaseResponse.Success -> {
                    val datap = it.data?.data
                    loadingdialog.dismissdialog()
                }

                is BaseResponse.Error -> {
                    loadingdialog.dismissdialog()
                }
                else -> {
                    loadingdialog.dismissdialog()
                }
            }
        }
//        binding.rvList.addOnScrollListener(object : EndlessRecyclerViewScrollListener(linearLayoutManager) {
//            override fun onScrolled(view: RecyclerView, dx: Int, dy: Int) {
//                super.onScrolled(view, dx, dy)
//            }
//
//            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
//                super.onScrollStateChanged(recyclerView, newState)
//            }
//
//            override fun onLoadMore(page: Int, totalItemsCount: Int, view: RecyclerView?) {
//                viewModel.getListChart(page+1, this@CartActivity)
//            }
//        })

        binding.cbAll.setOnCheckedChangeListener { buttonView, isChecked ->
            if(isChecked){
                binding.tvDelete.visibility = View.VISIBLE
                binding.btnOrder.visibility = View.VISIBLE
                CartAdapter.setCheckedAll()
            }else{
                CartAdapter.setUnCheckedAll()
                binding.tvDelete.visibility = View.GONE
                binding.btnOrder.visibility = View.GONE
            }
        }
        binding.tvDelete.setOnClickListener {
            val qtyslected = CartAdapter.getDataCheked().size
            val dialog = ConfirmationDialog(
                context = this,
                title = "Apakah Anda yakin akan menghapus $qtyslected item?",
                onYesClicked = {
                    val allata = CartAdapter.getData().size
                    if(binding.cbAll.isChecked||allata==qtyslected){
                        val carts =  CartAdapter.getDataCheked()
                        for (i in carts.indices){
                            viewModel.deleteChartItem(this,carts[i].systemid?:"0")
                            CartAdapter.clearData()
                        }
                        binding.tvDelete.visibility = View.GONE
                        binding.cvBottom.visibility = View.GONE
                    }else{
                        val carts =  CartAdapter.getDataCheked()
                        for (i in carts.indices){
                            viewModel.deleteChartItem(this,carts[i].systemid?:"0")
                        }
                        if(carts.size>1){
                            CartAdapter.deleteDataSelected()
                        }
                        else{
                            val carts =  CartAdapter.getDataCheked()
                            for (i in carts.indices){
                                CartAdapter.deleteData(carts[i])
                            }

                        }
                    }
                },
                onNoClicked = {
                    // Aksi jika tombol "Tidak" ditekan
                }
            )
            dialog.show()

        }
        binding.btnOrder.setOnClickListener {
            val intent = Intent(this@CartActivity, ChooseCustomerActivity::class.java)
            val datacart = CartAdapter.getDataCheked()
            val items = ArrayList<Item>()
            for(i in datacart.indices){
                val item = Item(
                    itemId = datacart[i].systemid,
                    metricId = datacart[i].metricId,
                    sortOrder = i,
                    unitPrice = datacart[i].price,
                    qty = datacart[i].qty
                )
                items.add(item)
            }

            val sales = SalesQuoteRequest(
                systemid = "", docNo = "", customerId = "", items = items
            )
            val param = Gson().toJson(sales)
            intent.putExtra("data", param.toString())
            startActivity(intent)
        }
    }
    fun showLoading() {
        binding.pbLoading.visibility = View.VISIBLE
    }

    fun stopLoading() {
        binding.pbLoading.visibility = View.GONE
    }
    fun initAdapter() {
        CartAdapter = CartAdapter (this)
        linearLayoutManager = LinearLayoutManager(this@CartActivity)
    }

    override fun onResume() {
        super.onResume()
        datas.clear()
        CartAdapter.clearData()
        viewModel.getListChart(1,this)
        binding.cbAll.setChecked(false)
        binding.tvDelete.visibility = View.GONE
        binding.btnOrder.visibility = View.GONE

    }

    override fun onItemClick(position: Int, item: Cart) {
        TODO("Not yet implemented")
    }

    override fun deleteCart(position: Int, item: Cart) {
        if(CartAdapter.getDataCheked().isNotEmpty()) {
            binding.tvDelete.visibility = View.VISIBLE
            binding.btnOrder.visibility=View.VISIBLE
        }
        else {
            binding.tvDelete.visibility = View.GONE
            binding.btnOrder.visibility = View.GONE
        }
    }

    override fun plusCart(position: Int, item: Cart) {
        if(CartAdapter.getDataCheked().isNotEmpty()) binding.btnOrder.visibility=View.VISIBLE
        val param = qtyCartRequest(item.qty)
        viewModel.updateQtyChartItem(this,item.systemid?:"",param)
    }

    override fun minusCart(position: Int, item: Cart) {
        if(CartAdapter.getDataCheked().isEmpty()) {
            binding.tvDelete.visibility = View.GONE
            binding.btnOrder.visibility=View.GONE
        }
        val param = qtyCartRequest(item.qty)
        viewModel.updateQtyChartItem(this,item.systemid?:"",param)
    }
}
