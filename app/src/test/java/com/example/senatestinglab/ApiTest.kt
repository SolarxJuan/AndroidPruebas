package com.example.senatestinglab

import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ApiTest {

    private lateinit var server: MockWebServer
    private lateinit var apiService: ApiService

    @Before
    fun setup() {
        server = MockWebServer()
        apiService = Retrofit.Builder()
            .baseUrl(server.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    @Test
    fun obtenerPost1DebeRetornarTituloCorrecto() = runTest {
        val mockResponse = MockResponse()
            .setResponseCode(200)
            .setBody("""{"id": 1, "title": "Prueba SENA", "body": "Contenido de prueba"}""")

        server.enqueue(mockResponse)

        val response = apiService.getFirstPost()

        assertEquals("Prueba SENA", response.title)
        assertEquals(1, response.id)
    }

    @After
    fun tearDown() {
        server.shutdown()
    }
}