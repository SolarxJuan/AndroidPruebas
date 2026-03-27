package com.example.senatestinglab

object InscriptionValidator {
    fun esValida(edad: Int, tieneDocumento: Boolean): Boolean {
        return edad >= 16 && tieneDocumento
    }
}