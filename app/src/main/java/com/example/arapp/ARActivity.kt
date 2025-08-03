package com.example.arapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat as CoreContextCompat
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class ARActivity : AppCompatActivity() {

    private lateinit var previewView: PreviewView
    private lateinit var instructionText: TextView
    private lateinit var overlayContainer: FrameLayout
    private lateinit var drill: Drill
    private lateinit var cameraExecutor: ExecutorService

    private var currentMarker: ImageView? = null

    companion object {
        private const val CAMERA_PERMISSION_CODE = 100
        private const val TAG = "ARActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ar)

        // Get the selected drill from intent
        drill = intent.getParcelableExtra("selected_drill") ?: run {
            Toast.makeText(this, "No drill data received", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Check camera permission
        if (!checkCameraPermission()) {
            requestCameraPermission()
            return
        }

        setupViews()
        startCamera()
    }

    private fun setupViews() {
        instructionText = findViewById(R.id.instructionText)
        instructionText.text = "Tap anywhere to place ${drill.name} marker"

        previewView = findViewById(R.id.previewView)
        overlayContainer = findViewById(R.id.overlayContainer)

        cameraExecutor = Executors.newSingleThreadExecutor()

        // Set up touch listener for the entire view
        overlayContainer.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                placeDrillMarker(event.x, event.y)
            }
            true
        }
    }

    private fun placeDrillMarker(x: Float, y: Float) {
        // Remove previous marker if exists
        currentMarker?.let {
            overlayContainer.removeView(it)
        }

        // Create a new marker (colored circle)
        val marker = ImageView(this).apply {
            val size = 120 // Size in pixels
            layoutParams = FrameLayout.LayoutParams(size, size).apply {
                leftMargin = (x - size/2).toInt()
                topMargin = (y - size/2).toInt()
            }

            // Set color based on drill type
            val drawableRes = when (drill.id) {
                1 -> android.R.drawable.presence_online // Green circle
                2 -> android.R.drawable.presence_busy   // Red circle
                3 -> android.R.drawable.presence_away   // Blue circle
                else -> android.R.drawable.presence_invisible // Gray circle
            }
            setImageResource(drawableRes)

            // Add some visual effects
            alpha = 0.8f
            scaleX = 0.5f
            scaleY = 0.5f

            // Animate the marker appearing
            animate()
                .scaleX(1.0f)
                .scaleY(1.0f)
                .alpha(1.0f)
                .setDuration(300)
                .start()
        }

        // Add marker to overlay
        overlayContainer.addView(marker)
        currentMarker = marker

        // Update instruction text
        instructionText.text = "${drill.name} marker placed! Tap elsewhere to move it."

        Log.d(TAG, "Drill marker placed at ($x, $y) for: ${drill.name}")
    }

    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)

        cameraProviderFuture.addListener({
            val cameraProvider: ProcessCameraProvider = cameraProviderFuture.get()

            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider(previewView.surfaceProvider)
            }

            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(this, cameraSelector, preview)
            } catch (exc: Exception) {
                Log.e(TAG, "Use case binding failed", exc)
                Toast.makeText(this, "Camera initialization failed", Toast.LENGTH_SHORT).show()
            }

        }, CoreContextCompat.getMainExecutor(this))
    }

    private fun checkCameraPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestCameraPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.CAMERA),
            CAMERA_PERMISSION_CODE
        )
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                setupViews()
                startCamera()
            } else {
                Toast.makeText(this, "Camera permission is required for AR", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        cameraExecutor.shutdown()
    }
}
