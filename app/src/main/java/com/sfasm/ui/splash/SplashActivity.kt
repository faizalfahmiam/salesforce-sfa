package com.sfasm.ui.splash

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import com.sfasm.databinding.ActivitySplashBinding
import com.sfasm.ui.auth.LoginActivity
import com.sfasm.ui.home.HomeActivity
import com.sfasm.utils.SessionManager

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        val token = SessionManager.getToken(this)
        if (!token.isNullOrBlank()) {
            binding.btEnter.visibility= View.INVISIBLE
            Handler(Looper.getMainLooper()).postDelayed({
                navigateToHome()
            }, 1000)
        }
        binding.btEnter.setOnClickListener {
            navigateToLogin()
        }
    }
    private fun navigateToHome() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
    }
    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
        startActivity(intent)
    }

    override fun onResume() {
        super.onResume()
        val token = SessionManager.getToken(this)
        if (!token.isNullOrBlank()) {
            binding.btEnter.visibility= View.INVISIBLE
            Handler(Looper.getMainLooper()).postDelayed({
                navigateToHome()
            }, 1000)
        }
    }
}