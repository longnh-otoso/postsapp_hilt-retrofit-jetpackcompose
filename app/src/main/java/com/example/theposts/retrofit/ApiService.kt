package com.example.theposts.retrofit

import retrofit2.http.GET

interface ApiService {

    @GET("posts")
    suspend fun getPosts(): List<Postdata>
}