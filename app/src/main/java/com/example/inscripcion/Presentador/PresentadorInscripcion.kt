package com.example.inscripcion.Presentador

import com.example.inscripcion.Contrato.ContratoInscripcion
import com.example.inscripcion.Modelo.ModeloInscripcion

class PresentadorInscripcion(private val vista: ContratoInscripcion.inscripcionView):
    ContratoInscripcion.inscripcionPresenter{

    private val modelo: ContratoInscripcion.inscripcionModel= ModeloInscripcion()

    override fun montoPagar(promedio: Float) {
        if(modelo.validarProm(promedio)==true)
        {
            val total=modelo.montoPagar(promedio)
            vista.showMonto(total)
        }
        else{
            vista.showError(0f)
        }
    }

}