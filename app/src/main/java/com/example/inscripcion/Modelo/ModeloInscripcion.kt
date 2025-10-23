package com.example.inscripcion.Modelo

import com.example.inscripcion.Contrato.ContratoInscripcion

class ModeloInscripcion: ContratoInscripcion.inscripcionModel {
    override fun montoPagar(promedio: Float): Float {

        var Total:Float=1500f
        val desc: Float
        if (promedio>=9.5)
        {
            desc= 40*1500/100f;
            Total=Total-desc
            return Total
        }
        else if (promedio>=8.5 && promedio<9.5){
            desc=1500*20/100f
            Total=Total-desc
            return Total
        }
        else{
            return Total
        }
    }

    override fun validarProm(promedio: Float): Boolean {
        if(promedio>0 && promedio<=10)
            return true
        else
            return false
    }
}