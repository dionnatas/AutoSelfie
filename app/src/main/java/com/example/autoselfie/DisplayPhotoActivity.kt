package com.example.autoselfie

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.autoselfie.databinding.ActivityDisplayPhotoBinding

class DisplayPhotoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDisplayPhotoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDisplayPhotoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val uri = intent.getStringExtra(EXTRA_URI)?.let(Uri::parse)
        binding.imageView.setImageURI(uri)

        binding.btnEnviar.setOnClickListener {
           finish()
        }
        binding.btnFechar.setOnClickListener {
            finish()
        }
    }

    companion object { const val EXTRA_URI = "photo_uri" }
}
