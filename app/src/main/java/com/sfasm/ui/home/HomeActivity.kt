package com.sfasm.ui.home

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.sfasm.R
import com.sfasm.databinding.ActivityHomeBinding
import com.sfasm.ui.auth.LoginActivity
import com.sfasm.ui.cart.CartActivity
import com.sfasm.ui.profile.ProfileActivity
import com.sfasm.utils.SessionManager

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    lateinit var bottomNav : BottomNavigationView
    private lateinit var gestureDetector: GestureDetector
    private val swipeSensitivity = 100
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        val adapter = ViewPagerAdapter(this)

        gestureDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onFling(
                event1: MotionEvent?,
                event2: MotionEvent,
                velocityX: Float,
                velocityY: Float
            ): Boolean {
                if (event1?.x!! < swipeSensitivity) {
                    if (event2.x - event1.x > swipeSensitivity) {
                        if (binding.viewPager.currentItem > 0) {
                            binding.viewPager.setCurrentItem(
                                binding.viewPager.currentItem - 1,
                                true
                            )
                        }
                    } else if (event1.x - event2.x > swipeSensitivity) {
                        if (binding.viewPager.currentItem < binding.viewPager.adapter?.itemCount ?: 0 - 1) {
                            binding.viewPager.setCurrentItem(
                                binding.viewPager.currentItem + 1,
                                true
                            )
                        }
                    }
                }
                return true
            }
        })
        binding.viewPager.adapter = adapter
        binding.bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.home -> {
                    binding.viewPager.currentItem = 0
                    true
                }
                R.id.Customer -> {
                    binding.viewPager.currentItem = 1
                    true
                }
                R.id.Visit -> {
                    binding.viewPager.currentItem = 2
                    true
                }
                R.id.SalesOrder -> {
                    binding.viewPager.currentItem = 3
                    true
                }

                R.id.Product -> {
                    binding.viewPager.currentItem = 4
                    true
                }

                else -> {
                    binding.viewPager.currentItem = 0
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
    private  fun loadFragment(fragment: Fragment){
        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.container,fragment)
        transaction.commit()
    }
    fun<T> Any.safeCast(): T? {
        return this as? T
    }
}