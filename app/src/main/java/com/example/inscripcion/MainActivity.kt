package com.example.inscripcion

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.inscripcion.Contrato.ContratoInscripcion
import com.example.inscripcion.Presentador.PresentadorInscripcion

class MainActivity : AppCompatActivity(), ContratoInscripcion.inscripcionView {

private lateinit var presentador: ContratoInscripcion.inscripcionPresenter
    private lateinit var nombre: String
    private lateinit var carrera: String
    fun setPresentador(presentador: ContratoInscripcion.inscripcionPresenter){
        this.presentador=presentador
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val btnCalcular=findViewById<Button>(R.id.btnCalcular)
        val txtNombre=findViewById<EditText>(R.id.edtNombre)
        val txtMatricula=findViewById<EditText>(R.id.edtMatricula)
        val txtPromedio=findViewById<EditText>(R.id.edtPromedio)
        val spinner=findViewById<Spinner>(R.id.spnCarreras)
        val opciones=arrayOf("Ingeniera en Software","Ingenieria Mecatronica","Ingenieria civil","Ingenieria Industrial")
        val adaptador= ArrayAdapter<String>(this,androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,opciones)
        spinner.adapter=adaptador

        presentador= PresentadorInscripcion(this)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnCalcular.setOnClickListener {
            nombre=txtNombre.text.toString()
            carrera=spinner.selectedItem.toString()
            val promedio=txtPromedio.text.toString().toFloat()
            presentador.montoPagar(promedio)
        }
    }

    override fun showMonto(total: Float) {
        val intent= Intent(this, ActivityResultado::class.java)
        intent.putExtra("nombre",nombre)
        intent.putExtra("carrera",carrera)
        intent.putExtra("resultado",total)
        startActivity(intent)
    }

    override fun showError(msg: Float) {
        val intent= Intent(this, ActivityResultado::class.java)
        intent.putExtra("nombre",nombre)
        intent.putExtra("carrera",carrera)
        intent.putExtra("resultado",msg)
        startActivity(intent)
    }
}