package com.example.senatestinglab

object CalculadoraSalarial {
    fun calcularSalarioNeto(salarioBruto: Double): Double {
        val salud = salarioBruto * 0.08
        val pension = salarioBruto * 0.08
        val descuentoTotal = salud + pension
        return salarioBruto - descuentoTotal
    }
}