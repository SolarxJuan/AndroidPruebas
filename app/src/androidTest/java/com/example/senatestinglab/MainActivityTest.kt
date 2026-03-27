package com.example.senatestinglab

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import org.junit.Rule
import org.junit.Test

class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun validarSaludosUsuario() {
        onView(withId(R.id.etNombre))
            .perform(typeText("Aprendiz SENA"), closeSoftKeyboard())

        onView(withId(R.id.btnSaludar)).perform(click())

        onView(withId(R.id.tvResultado))
            .check(matches(withText("Bienvenido, Aprendiz SENA")))
    }
}