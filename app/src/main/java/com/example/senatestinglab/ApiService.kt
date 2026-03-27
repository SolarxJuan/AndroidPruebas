package com.example.senatestinglab

import retrofit2.http.GET

interface ApiService {
    @GET("posts/1")
    suspend fun getFirstPost(): Post
}