package com.example.autoselfie

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.autoselfie.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var pendingAction: (() -> Unit)? = null

    private val requestPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnManual.setOnClickListener {
            ensureCameraPermission {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, ManualCameraFragment())
                    .addToBackStack(null)
                    .commit()
            }
        }

        binding.btnAuto.setOnClickListener {
            ensureCameraPermission {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, AutoCameraFragment())
                    .addToBackStack(null)
                    .commit()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        println("Resume MainActivity")
    }

    private fun ensureCameraPermission(onGranted: () -> Unit) {
        val granted = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            onGranted()
        } else {
            pendingAction = onGranted
            requestPermission.launch(Manifest.permission.CAMERA)
        }
    }
}
