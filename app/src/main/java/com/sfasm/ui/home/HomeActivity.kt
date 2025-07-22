package com.sfasm.ui.home

import android.Manifest
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.GestureDetector
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.sfasm.R
import com.sfasm.databinding.ActivityHomeBinding
import com.sfasm.service.LocationService
import com.sfasm.ui.auth.LoginActivity
import com.sfasm.ui.cart.CartActivity
import com.sfasm.ui.customer.CustomerFragment
import com.sfasm.ui.product.ProductFragment
import com.sfasm.ui.profile.ProfileActivity
import com.sfasm.ui.salesorder.SalesOrderFragment
import com.sfasm.ui.visit.VisitFragment
import com.sfasm.utils.SessionManager

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val viewModel by viewModels<HomeViewModel>()
    lateinit var bottomNav : BottomNavigationView
    private lateinit var gestureDetector: GestureDetector
    private val swipeSensitivity = 100
    @RequiresApi(Build.VERSION_CODES.Q)
    val permissions = arrayOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.ACCESS_BACKGROUND_LOCATION
    )

    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        startLocationService(this)
        openFragment(HomeFragment())
        viewModel.getUser(this)
        binding.bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.home -> {
                    openFragment(HomeFragment())
                    true
                }
                R.id.Customer -> {
                    openFragment(CustomerFragment())
                    true
                }
                R.id.Visit -> {
                    openFragment(VisitFragment())
                    true
                }
                R.id.SalesOrder -> {
                    openFragment(SalesOrderFragment())
                    true
                }

                R.id.Product -> {
                    openFragment(ProductFragment())
                    true
                }

                else -> {
                    openFragment(HomeFragment())
                    true
                }
            }
        }
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                when (position) {
                    0 -> binding.bottomNav.menu.findItem(R.id.Home).isChecked = true
                    1 -> binding.bottomNav.menu.findItem(R.id.Customer).isChecked = true
                    2 -> binding.bottomNav.menu.findItem(R.id.Visit).isChecked = true
                    3 -> binding.bottomNav.menu.findItem(R.id.SalesOrder).isChecked = true
                    4 -> binding.bottomNav.menu.findItem(R.id.Product).isChecked = true
                }
            }
        })
        val token = SessionManager.getToken(this)
        if (token.isNullOrBlank()) {
            SessionManager.clearData(this)
            val intent = Intent(this, LoginActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
            startActivity(intent)
        }
        binding.ivCart.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }

        binding.ivProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
//        binding.btnLogout.setOnClickListener {
//            SessionManager.clearData(this)
//            val intent = Intent(this, LoginActivity::class.java)
//            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
//            intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
//            startActivity(intent)
//        }
    }
    private  fun openFragment(fragment: Fragment){
        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.container,fragment)
        transaction.commit()
    }
    fun<T> Any.safeCast(): T? {
        return this as? T
    }
    fun startLocationService(context: Context) {
        val intent = Intent(context, LocationService::class.java)
        ContextCompat.startForegroundService(context, intent)
    }
}