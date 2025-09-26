package com.customersiddharth

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.customersiddharth.databinding.ActivityCustomCaptureBinding
import com.journeyapps.barcodescanner.CaptureManager
import com.journeyapps.barcodescanner.DecoratedBarcodeView

class CustomCaptureActivity : AppCompatActivity() {
    private lateinit var captureManager: CaptureManager
    private lateinit var barcodeView: DecoratedBarcodeView
    private lateinit var binding: ActivityCustomCaptureBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCustomCaptureBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get the barcode view from the layout
        barcodeView = binding.zxingBarcodeScanner

        // Initialize the CaptureManager
        captureManager = CaptureManager(this, barcodeView)
        captureManager.initializeFromIntent(intent, savedInstanceState)
        captureManager.decode() // Start decoding for QR or Barcode
    }

    override fun onResume() {
        super.onResume()
        captureManager.onResume()
    }

    override fun onPause() {
        super.onPause()
        captureManager.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        captureManager.onDestroy()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        captureManager.onSaveInstanceState(outState)
    }
}