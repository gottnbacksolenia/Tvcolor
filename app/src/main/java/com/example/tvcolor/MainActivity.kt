package com.example.tvcolor

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import android.widget.TextView
import android.widget.ViewFlipper
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private val REQUEST_CODE_CAPTURE = 1001
    private lateinit var colorText: TextView
    private lateinit var colorPreview: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        colorText = findViewById(R.id.colorText)
        colorPreview = findViewById(R.id.colorPreview)

        val projectionManager = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
        val captureIntent = projectionManager.createScreenCaptureIntent()
        startActivityForResult(captureIntent, REQUEST_CODE_CAPTURE)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_CODE_CAPTURE && resultCode == Activity.RESULT_OK && data != null) {
            colorText.text = "Ekran yakalama izni verildi."
            // TODO: Burada yakalanan kareden ortalama renk hesaplama eklenecek
        } else {
            colorText.text = "Erişim reddedildi."
        }
    }

    private fun averageColor(bitmap: Bitmap): Int {
        var redSum = 0L
        var greenSum = 0L
        var blueSum = 0L
        val total = bitmap.width * bitmap.height

        for (x in 0 until bitmap.width step 10) {
            for (y in 0 until bitmap.height step 10) {
                val pixel = bitmap.getPixel(x, y)
                redSum += (pixel shr 16) and 0xFF
                greenSum += (pixel shr 8) and 0xFF
                blueSum += pixel and 0xFF
            }
        }

        return android.graphics.Color.rgb(
            (redSum / (total / 100)).toInt(),
            (greenSum / (total / 100)).toInt(),
            (blueSum / (total / 100)).toInt()
        )
    }
}