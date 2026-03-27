package com.example.senatestinglab

import org.junit.Assert.*
import org.junit.Test

class CalculadoraSalarialTest {

    @Test
    fun calcularSalarioNetoConSalarioBase() {
        val resultado = CalculadoraSalarial.calcularSalarioNeto(1000000.0)
        assertEquals(840000.0, resultado, 0.01)
    }

    @Test
    fun calcularSalarioNetoConSalarioMinimo() {
        val resultado = CalculadoraSalarial.calcularSalarioNeto(1423500.0)
        assertEquals(1195740.0, resultado, 0.01)
    }

    @Test
    fun calcularSalarioNetoConCero() {
        val resultado = CalculadoraSalarial.calcularSalarioNeto(0.0)
        assertEquals(0.0, resultado, 0.01)
    }
}