package com.example.inscripcion.Contrato

interface ContratoInscripcion {

interface inscripcionView{
    fun showMonto(total:Float)
    fun showError(msg: Float)
}
    interface inscripcionModel{
        fun montoPagar(promedio: Float): Float
        fun validarProm(promedio:Float): Boolean
    }
    interface inscripcionPresenter{
        fun montoPagar(promedio: Float)
    }
}