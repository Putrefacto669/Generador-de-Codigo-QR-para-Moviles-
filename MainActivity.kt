package com.tu.paquete.qrgenerator

import android.graphics.Bitmap
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doOnTextChanged
import com.google.android.material.textfield.TextInputEditText
import com.google.zxing.BarcodeFormat
import com.google.zxing.WriterException
import com.google.zxing.common.BitMatrix
import com.google.zxing.qrcode.QRCodeWriter

class MainActivity : AppCompatActivity() {

    private lateinit var editTextUrl: TextInputEditText
    private lateinit var buttonGenerate: Button
    private lateinit var imageViewQr: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextUrl = findViewById(R.id.editTextUrl)
        buttonGenerate = findViewById(R.id.buttonGenerate)
        imageViewQr = findViewById(R.id.imageViewQr)

        buttonGenerate.setOnClickListener {
            val url = editTextUrl.text.toString().trim()
            if (url.isEmpty()) {
                Toast.makeText(this, "Por favor ingresa un enlace", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            generateQrCode(url)
        }
    }

    private fun generateQrCode(text: String) {
        try {
            val qrCodeWriter = QRCodeWriter()
            val bitMatrix: BitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, 512, 512)
            val bitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888)

            for (x in 0 until 512) {
                for (y in 0 until 512) {
                    bitmap.setPixel(x, y, if (bitMatrix.get(x, y)) -0x1000000 else -0x1)
                }
            }

            imageViewQr.setImageBitmap(bitmap)
        } catch (e: WriterException) {
            Toast.makeText(this, "Error al generar el QR", Toast.LENGTH_SHORT).show()
            e.printStackTrace()
        }
    }
}
