package com.example.senatestinglab

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetallesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalles)

        val tvMensaje = findViewById<TextView>(R.id.tvMensaje)
        tvMensaje.text = "Pantalla de Detalles"
    }
}