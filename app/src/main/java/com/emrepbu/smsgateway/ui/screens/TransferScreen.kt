package com.emrepbu.smsgateway.ui.screens

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun TransferScreen() {
    AndroidView(factory = { context ->
        WebView(context).apply {
            webViewClient = WebViewClient()
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            loadUrl("https://script.google.com/macros/s/AKfycbxBITuXxupos3lr3VOL6RApAL5BN6iiqvBfu9gjaseX6IqS2vj1sf4HI8qRLhgZReYv6w/exec")
        }
    })
}
