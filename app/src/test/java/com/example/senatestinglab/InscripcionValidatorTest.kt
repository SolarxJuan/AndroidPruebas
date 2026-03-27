package com.example.senatestinglab

import org.junit.Assert.*
import org.junit.Test

class InscripcionValidatorTest {

    @Test
    fun edadMenor16RetornaFalso() {
        val resultado = InscriptionValidator.esValida(15, true)  // ← Con 't'
        assertFalse(resultado)
    }

    @Test
    fun edadCorrectaYDocumentoRetornaVerdadero() {
        val resultado = InscriptionValidator.esValida(18, true)  // ← Con 't'
        assertTrue(resultado)
    }

    @Test
    fun edadCorrectaPeroSinDocumentoRetornaFalso() {
        val resultado = InscriptionValidator.esValida(18, false) // ← Con 't'
        assertFalse(resultado)
    }
}