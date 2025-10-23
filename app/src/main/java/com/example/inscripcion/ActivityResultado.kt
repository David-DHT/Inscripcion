package com.example.inscripcion

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ActivityResultado : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)

        val txvNombre=findViewById<TextView>(R.id.txvNombre)
        val txvCarrera=findViewById<TextView>(R.id.txvCarrera)
        val txvResultado=findViewById<TextView>(R.id.txvTotal)
        val bundle=intent
        val nombre=bundle.getStringExtra("nombre")
        val matricula=bundle.getStringExtra("carrera")
        val total=bundle.getFloatExtra("resultado",0f)
        txvNombre.text=nombre
        txvCarrera.text=matricula
        txvResultado.text=total.toString()




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}