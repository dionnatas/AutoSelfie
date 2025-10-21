package com.example.autoselfie.ml

import android.graphics.Rect
import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.face.FaceDetection
import com.google.mlkit.vision.face.FaceDetectorOptions
import kotlin.math.abs

class FaceAnalyzer(
    private val onCenteredFace: () -> Unit,
    private val getPreviewSize: () -> Pair<Int, Int>,
    private val centerTolerance: Float = 0.20f
) : ImageAnalysis.Analyzer {

    private val options = FaceDetectorOptions.Builder()
        .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_FAST)
        .setLandmarkMode(FaceDetectorOptions.LANDMARK_MODE_NONE)
        .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_NONE)
        .enableTracking()
        .build()

    private val detector = FaceDetection.getClient(options)
    @Volatile private var shotTaken = false

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image ?: run { imageProxy.close(); return }
        val rotation = imageProxy.imageInfo.rotationDegrees
        val image = InputImage.fromMediaImage(mediaImage, rotation)

        detector.process(image)
            .addOnSuccessListener { faces ->
                if (shotTaken) return@addOnSuccessListener
                if (faces.isNotEmpty()) {
                    val (pw, ph) = getPreviewSize()
                    val cx = pw / 2f
                    val cy = ph / 2f
                    val box = faces.first().boundingBox
                    if (isCentered(box, cx, cy, pw, ph)) {
                        shotTaken = true
                        onCenteredFace()
                    }
                }
            }
            .addOnCompleteListener { imageProxy.close() }
    }

    private fun isCentered(box: Rect, cx: Float, cy: Float, pw: Int, ph: Int): Boolean {
        val bx = box.centerX().toFloat()
        val by = box.centerY().toFloat()
        val tolX = pw * centerTolerance
        val tolY = ph * centerTolerance
        return abs(bx - cx) <= tolX && abs(by - cy) <= tolY
    }
}
