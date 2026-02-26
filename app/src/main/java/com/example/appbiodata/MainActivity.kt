package com.example.appbiodata

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val foto = findViewById<ImageView>(R.id.imageViewFoto)
        val nama = findViewById<TextView>(R.id.textViewNama)
        val nim = findViewById<TextView>(R.id.textViewNIM)
        val pendidikan = findViewById<TextView>(R.id.textViewPendidikan)

        nama.text = "Devi Zhafira Alya Augusta"
        nim.text = "245150707111006"
        pendidikan.text = """
            SD: SDN Tisnonegaran 2 Probolinggo
            SMP: SMPN 1 Probolinggo
            SMA: SMAS AL-MAAHIRA IIBS MALANG
            Universitas: Universitas Brawijaya - Teknologi Informasi
        """.trimIndent()
    }
}