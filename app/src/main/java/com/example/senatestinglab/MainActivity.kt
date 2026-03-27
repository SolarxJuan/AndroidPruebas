package com.example.senatestinglab

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val btnSaludar = findViewById<Button>(R.id.btnSaludar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val btnIrADetalles = findViewById<Button>(R.id.btnIrADetalles)

        btnSaludar.setOnClickListener {
            val nombre = etNombre.text.toString()
            tvResultado.text = "Bienvenido, $nombre"
        }

        btnIrADetalles.setOnClickListener {
            val intent = Intent(this, DetallesActivity::class.java)
            startActivity(intent)
        }
    }
}