package com.mesai.sayaci

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import java.net.HttpURLConnection
import java.net.URL
import java.io.File
import java.util.concurrent.Executors

class MainActivity : Activity() {

    private lateinit var webView: WebView

    private val updateUrl =
        "https://omersaid18.github.io/mobil_uygulama_mesai_sayaci/index.html"

    private val executor = Executors.newSingleThreadExecutor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.allowFileAccess = true
        webView.webViewClient = WebViewClient()

        setContentView(webView)

        loadApplication()
    }

    private fun loadApplication() {
        val localFile = File(filesDir, "index.html")

        executor.execute {
            try {
                val connection = URL(updateUrl).openConnection()
                    as HttpURLConnection

                connection.connectTimeout = 10000
                connection.readTimeout = 15000
                connection.connect()

                val content = connection.inputStream.use {
                    it.readBytes()
                }

                val tempFile = File(filesDir, "index.tmp")
                tempFile.writeBytes(content)

                val newFile = File(filesDir, "index.html")
                if (!tempFile.renameTo(newFile)) {
                    tempFile.copyTo(newFile, overwrite = true)
                    tempFile.delete()
                }

                connection.disconnect()

            } catch (e: Exception) {
                // İnternet yoksa mevcut dosya kullanılacak.
            }

            runOnUiThread {
                if (localFile.exists()) {
                    webView.loadUrl("file://${localFile.absolutePath}")
                } else {
                    Toast.makeText(
                        this,
                        "Uygulama için internet bağlantısı gerekiyor.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    override fun onDestroy() {
        executor.shutdown()
        webView.destroy()
        super.onDestroy()
    }
}
