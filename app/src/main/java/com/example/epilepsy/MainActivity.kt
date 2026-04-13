package com.example.epilepsy

import android.content.Context
import android.graphics.Color
import android.hardware.camera2.CameraAccessException
import android.hardware.camera2.CameraManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class MainActivity : AppCompatActivity() {
    private var isTorchOn = false
    override fun onCreate(savedInstanceState: Bundle?) {

        val rainbowColors = listOf(
            Color.RED,
            Color.rgb(255, 165, 0), // Orange
            Color.YELLOW,
            Color.GREEN,
            Color.BLUE,
            Color.rgb(75, 0, 130),  // Indigo
            Color.rgb(238, 130, 238) // Violet
        )
        super.onCreate(savedInstanceState)
        //var color = 5000
        val view = this.getWindow().getDecorView()
        lifecycleScope.launch {
            while(true){
                for (color in rainbowColors) {
                    toggleFlashlight(false)
                    // Show the rainbow color
                    window.decorView.setBackgroundColor(color)
                    delay(20)
                    toggleFlashlight(true)
                    delay(20)
                }

            }

        }



    }
    private fun toggleFlashlight(status: Boolean) {
        val cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager

        try {
            // Usually, the rear camera with flash is the first ID (index 0)
            val cameraId = cameraManager.cameraIdList[0]
            cameraManager.setTorchMode(cameraId, status)
            isTorchOn = status
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        } catch (e: ArrayIndexOutOfBoundsException) {
            // This happens if the device has no camera/flash
            e.printStackTrace()
        }
    }
}