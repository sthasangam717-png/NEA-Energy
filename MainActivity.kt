package com.neaenergy.app

import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        webView = WebView(this)
        setContentView(webView)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.allowFileAccess = true
        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()
        webView.addJavascriptInterface(AndroidBridge(), "AndroidBridge")
        webView.loadUrl("file:///android_asset/index.html")
    }

    inner class AndroidBridge {
        @JavascriptInterface
        fun authenticateAdmin() {
            runOnUiThread {
                val authenticators = BiometricManager.Authenticators.BIOMETRIC_STRONG
                val manager = BiometricManager.from(this@MainActivity)
                if (manager.canAuthenticate(authenticators) != BiometricManager.BIOMETRIC_SUCCESS) {
                    webView.evaluateJavascript("window.__adminAuthDone && window.__adminAuthDone(false)", null)
                    return@runOnUiThread
                }
                val executor = ContextCompat.getMainExecutor(this@MainActivity)
                val prompt = BiometricPrompt(this@MainActivity, executor,
                    object : BiometricPrompt.AuthenticationCallback() {
                        override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                            webView.evaluateJavascript("window.__adminAuthDone && window.__adminAuthDone(true)", null)
                        }
                        override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                            webView.evaluateJavascript("window.__adminAuthDone && window.__adminAuthDone(false)", null)
                        }
                        override fun onAuthenticationFailed() { /* Android keeps prompt open for another scan */ }
                    })
                val info = BiometricPrompt.PromptInfo.Builder()
                    .setTitle("Unlock Nea Energy Admin")
                    .setSubtitle("Verify your fingerprint to access Admin Mode")
                    .setNegativeButtonText("Use Admin PIN")
                    .setAllowedAuthenticators(authenticators)
                    .build()
                prompt.authenticate(info)
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        webView.evaluateJavascript("if(document.getElementById('adminPage').classList.contains('active')){showPage('home')}else if(document.getElementById('detailsPage').classList.contains('active')){showPage('history')}else{showPage('home')}", null)
    }
}
