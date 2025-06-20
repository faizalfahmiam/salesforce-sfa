package com.sfasm.ui.visit

import android.Manifest
import android.content.ContentValues
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.request.CheckInRequest
import com.sfasm.databinding.ActivityVisitCustomerBinding
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date

class VisitCustomerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVisitCustomerBinding
    private val viewModel by viewModels<VisitViewModel>()
    private val PERMISSION_CODE = 1000
    private val IMAGE_CAPTURE_CODE = 1001
    private val MY_CAMERA_REQUEST_CODE = 100
    var vFilename: String = ""
    var idSystem="0"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVisitCustomerBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        binding.btnBack.setOnClickListener {
            onBackPressed()
        }
        viewModel.DetailcheckInResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    val data = it.data?.data
                    binding.tvCustomerName.text = data?.name
                    binding.tvCustomerAddress.text = data?.street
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
        viewModel.checkInRequestResult.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showLoading()
                }

                is BaseResponse.Success -> {
                    stopLoading()
                    it.data?.message?.let { it1 -> longToast(it1) }
                    onBackPressed()
                }

                is BaseResponse.Error -> {
                    processError(it.msg)
                    onBackPressed()
                }
                else -> {
                    stopLoading()
                }
            }
        }
        val intent = intent
        val brandid = intent.getStringExtra("brandid")
        idSystem= brandid ?: "0"
        val statusconsumen = intent.getStringExtra("status")
        viewModel.getDetailCheckIn(brandid ?: "0", this)

        binding.btnSaveVisit.setOnClickListener {
            if (checkSelfPermission(Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(
                    arrayOf(Manifest.permission.CAMERA),
                    MY_CAMERA_REQUEST_CODE)
            }else{
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    openCamera()
                } else {
                    longToast("Sorry you're version android is not support, Min Android 6.0 (Marsmallow)")
                }
            }
        }
    }
    fun showLoading() {
        binding.pbLoading.visibility = View.VISIBLE
    }

    fun stopLoading() {
        binding.pbLoading.visibility = View.GONE
    }
    fun processError(msg: String?) {
        showToast("Error:" + msg)
    }
    fun showToast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
    private fun openCamera() {
        val values = ContentValues()
        values.put(MediaStore.Images.Media.TITLE, "New Picture")
        values.put(MediaStore.Images.Media.DESCRIPTION, "From the Camera")

        //camera intent
        val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)

        // set filename
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss").format(Date())
        vFilename = "FOTO_" + timeStamp + ".jpg"

        // set direcory folder
        val file = File("/sdcard/niabsen/", vFilename);
        val image_uri = FileProvider.getUriForFile(this, this.getApplicationContext().getPackageName() + ".provider", file);

        cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, image_uri)
        startActivityForResult(cameraIntent, IMAGE_CAPTURE_CODE)
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        //called when user presses ALLOW or DENY from Permission Request Popup
        when(requestCode){
            PERMISSION_CODE -> {
                if (grantResults.size > 0 && grantResults[0] ==
                    PackageManager.PERMISSION_GRANTED){
                    //permission from popup was granted
                    openCamera()
                } else{
                    //permission from popup was denied
                    longToast("Permission denied")
                }
            }
            MY_CAMERA_REQUEST_CODE->{
                if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(this, "camera permission granted", Toast.LENGTH_LONG).show()
                    openCamera()
                } else {

                    Toast.makeText(this, "camera permission denied", Toast.LENGTH_LONG).show()

                }
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {

            //File object of camera image
            val file = File("/sdcard/niabsen/", vFilename);
           // longToast(file.toString())

            //Uri of camera image
            val uri = FileProvider.getUriForFile(this, this.getApplicationContext().getPackageName() + ".provider", file);
           // myImageView.setImageURI(uri)
            val note = binding.etVisitNotes.text.toString().trim()
            val lat = 0.0
            val long = 0.0
            val param=CheckInRequest(
                note = note,
                latitude = lat,
                longitude = long
            )
            viewModel.saveCheckIn(param,idSystem ?: "0",this@VisitCustomerActivity)
        }
    }
    fun longToast(str:String){
        Toast.makeText(this, "$str", Toast.LENGTH_SHORT).show()
    }
}
