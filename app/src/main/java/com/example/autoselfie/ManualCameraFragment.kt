package com.example.autoselfie

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.camera.core.ImageCapture
import androidx.fragment.app.Fragment
import com.example.autoselfie.camera.CameraXHelper
import com.example.autoselfie.databinding.FragmentCameraManualBinding

class ManualCameraFragment : Fragment() {
    private var _binding: FragmentCameraManualBinding? = null
    private val binding get() = _binding!!

    private lateinit var imageCapture: ImageCapture

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCameraManualBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        imageCapture = ImageCapture.Builder()
            .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
            .build()

        CameraXHelper.bindFrontCamera(viewLifecycleOwner, requireContext(), binding.previewView, imageCapture)

        binding.btnCapture.setOnClickListener {
            CameraXHelper.takePictureToMediaStore(requireContext(), imageCapture) { uri ->
                uri?.let {
                    val intent = Intent(requireContext(), DisplayPhotoActivity::class.java)
                    intent.putExtra(DisplayPhotoActivity.EXTRA_URI, it.toString())
                    startActivity(intent)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
