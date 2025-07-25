package com.sfasm.ui.customer

import R2.id.spinner
import android.Manifest
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NO_HISTORY
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.sfasm.base.BaseResponse
import com.sfasm.data.remote.request.CheckInRequest
import com.sfasm.data.remote.request.NewCustomerRequest
import com.sfasm.data.remote.response.CustomerCategory
import com.sfasm.data.remote.response.LoginResponse
import com.sfasm.databinding.ActivityAddCustomerBinding
import com.sfasm.ui.home.HomeActivity
import com.sfasm.utils.SessionManager
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date


class AddCustomerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCustomerBinding
    private val viewModel by viewModels<CustomerViewModel>()
    var dataCat= mutableListOf<CustomerCategory>()
    private val PERMISSION_CODE = 1000
    private val IMAGE_CAPTURE_CODE = 1001
    private val MY_CAMERA_REQUEST_CODE = 100
    var vFilename: String = ""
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
                    val dataCategory = it.data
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
                    Toast.makeText(this, it.data?.message, Toast.LENGTH_SHORT).show()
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
                val selectedItem = dataCat[position]
                idCategory= selectedItem.systemid!!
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
        binding.btnUploadPhoto.setOnClickListener {
            if (checkSelfPermission(Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(
                    arrayOf(Manifest.permission.CAMERA),
                    MY_CAMERA_REQUEST_CODE)
            }else{
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    openCamera()
                } else {
                    Toast.makeText(this, "Sorry you're version android is not support, Min Android 6.0 (Marsmallow)",Toast.LENGTH_SHORT).show()
                }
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

    fun hasCameraPermission(context: Context): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
    }
    private val requestCameraPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                // Camera permission granted, proceed with camera operations

            } else {
                // Camera permission denied, handle accordingly (e.g., show a message)
                requestCameraPermission()
            }
        }

    fun requestCameraPermission() {
        requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA)
    }
    private val CAMERA_REQUEST_CODE = 100

    private fun openCamera() {
        val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        startActivityForResult(cameraIntent, CAMERA_REQUEST_CODE)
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
                    requestCameraPermission()
                }
            }
            MY_CAMERA_REQUEST_CODE->{
                if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    //Toast.makeText(this, "camera permission granted", Toast.LENGTH_LONG).show()
                    openCamera()
                } else {
                    requestCameraPermission()
                    //Toast.makeText(this, "camera permission denied", Toast.LENGTH_LONG).show()

                }
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == CAMERA_REQUEST_CODE && resultCode == RESULT_OK) {
            val photo: Bitmap = data?.extras?.get("data") as Bitmap
            val temp = getRoundedCornerBitmap(photo,20F)
            binding.ivStorePhoto.setImageBitmap(temp)

        }
    }
    fun getRoundedCornerBitmap(bitmap: Bitmap, cornerRadius: Float): Bitmap {
        val output = Bitmap.createBitmap(bitmap.width, bitmap.height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)

        val paint = Paint().apply {
            isAntiAlias = true
            shader = BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
        }

        val rect = RectF(0f, 0f, bitmap.width.toFloat(), bitmap.height.toFloat())
        canvas.drawRoundRect(rect, cornerRadius, cornerRadius, paint)

        return output
    }
}
