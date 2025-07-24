package com.sfasm.ui.customer

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.sfasm.R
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
import com.sfasm.utils.PermissionUtils
import com.sfasm.utils.SessionManager
import java.text.NumberFormat
import java.util.Locale

class DetailCustomerActivity : AppCompatActivity(), OnMapReadyCallback  {

    private lateinit var binding: ActivityDetailCustomerBinding
    private val viewModel by viewModels<CustomerViewModel>()
    private lateinit var mMap: GoogleMap
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    var currentLatLngCus = LatLng(0.0,0.0)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailCustomerBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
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
                    currentLatLngCus =  LatLng(data?.latitude ?: 0.0,data?.longitude ?: 0.0)
                    binding.tvCustomerName.text = data?.name
                    binding.tvCustomerAddress.text = data?.address
                    if(data?.address==null){
                        binding.tvCustomerAddress.text = "Data belum tersedia"
                    }
                    binding.tvCustomerCredit.text = rupiah(data?.creditUsed?.toDouble())+"/"+rupiah(data?.creditLimit?.toDouble())
                    if(data?.creditLimit==null){
                        binding.tvCustomerCredit.text = "Data belum tersedia"
                    }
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

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return
        }
        enableMyLocation()
    }
    private fun enableMyLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 1)
            return
        }
        mMap.isMyLocationEnabled = true
        mMap.uiSettings.isMyLocationButtonEnabled = true
        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            location?.let {
                val currentLatLng = LatLng(it.latitude, it.longitude)
                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(currentLatLng, 17f))
                mMap.addMarker(MarkerOptions().position(currentLatLng).title("Kamu"))
                mMap.addMarker(MarkerOptions().position(currentLatLngCus).title("Konsumen"))
            }
        }
    }

}
