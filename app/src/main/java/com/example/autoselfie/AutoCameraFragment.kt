package com.example.autoselfie

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageCapture
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.autoselfie.camera.CameraXHelper
import com.example.autoselfie.databinding.FragmentCameraAutoBinding
import com.example.autoselfie.ml.FaceAnalyzer

class AutoCameraFragment : Fragment() {
    private var _binding: FragmentCameraAutoBinding? = null
    private val binding get() = _binding!!

    private lateinit var imageCapture: ImageCapture

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCameraAutoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        imageCapture = ImageCapture.Builder()
            .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
            .build()

        val analyzer = ImageAnalysis.Builder()
            .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
            .build()

        val faceAnalyzer = FaceAnalyzer(
            onCenteredFace = {
                CameraXHelper.takePictureToMediaStore(requireContext(), imageCapture) { uri ->
                    uri?.let {
                        val intent = Intent(requireContext(), DisplayPhotoActivity::class.java)
                        intent.putExtra(DisplayPhotoActivity.EXTRA_URI, it.toString())
                        startActivity(intent)
                    }
                }
            },
            getPreviewSize = {
                val w = binding.previewView.width
                val h = binding.previewView.height
                Pair(if (w > 0) w else 1, if (h > 0) h else 1)
            }
        )
        analyzer.setAnalyzer(ContextCompat.getMainExecutor(requireContext())) { image ->
            faceAnalyzer.analyze(image)
        }

        CameraXHelper.bindFrontCamera(viewLifecycleOwner, requireContext(), binding.previewView, imageCapture, analyzer)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
