package com.sfasm.networking

import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.google.gson.Gson
import com.sfasm.base.ResponseHandler
import com.sfasm.ui.auth.LoginActivity
import com.sfasm.utils.SessionManager
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import java.nio.charset.Charset
import java.nio.charset.UnsupportedCharsetException
import java.util.Locale

class SessionExpiredHandler(
    private val context: Context,
    private val gson: Gson
) : Interceptor {

    companion object {
        private val UTF8 = Charset.forName("UTF-8")
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val request: Request = chain.request()
        val response: Response = chain.proceed(request)


        val responseBody = response.body

        val source = responseBody?.source()
        source?.request(java.lang.Long.MAX_VALUE)

        val buffer = source?.buffer
        val contentType = responseBody?.contentType()

        if (response.code == 401 || response.code == 403) {
            publishSessionExpired()
            return response
        }
        if (response.code == 400) {
            try {
                val result = gson.fromJson(response.body.toString(), ResponseHandler::class.java)
                Toast.makeText(context, "${result.message}", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                e.printStackTrace()
            }
            return response
        }
        val charset: Charset?
        try {
            charset = contentType?.charset(UTF8)
        } catch (e: UnsupportedCharsetException) {
            return response
        }

        if (charset == null) {
            return response
        }

        return response
    }

    private fun String.isTokenExpired(): Boolean {
        if (isBlank()) return false
        val lowerCase = toLowerCase(Locale.getDefault())
        return lowerCase.contains("token") && lowerCase.contains("expired")
    }

    private fun publishSessionExpired() {
        SessionManager.clearData(context)
        val intent = Intent(context, LoginActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
        context.startActivity(intent)
    }
}