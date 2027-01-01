package com.aashu.phoneguard

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import okhttp3.OkHttpClient
import okhttp3.Request
import java.net.URLEncoder
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {

    private val botToken = "9199411291:AAFj6sADE6RQ7W4EnJVJ53E62fKZHFQKOVU"
    private val chatId = "6654557170"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this)
        textView.text = "PhoneGuard chal raha hai"
        textView.textSize = 20f
        setContentView(textView)

        sendTelegramMessage("Phone jud gaya ✅")
    }

    private fun sendTelegramMessage(text: String) {
        thread {
            try {
                val client = OkHttpClient()
                val encodedText = URLEncoder.encode(text, "UTF-8")
                val url = "https://api.telegram.org/bot$botToken/sendMessage?chat_id=$chatId&text=$encodedText"
                val request = Request.Builder().url(url).build()
                client.newCall(request).execute().close()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
