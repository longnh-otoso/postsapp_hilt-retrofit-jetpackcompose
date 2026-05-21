package com.example.theposts.repo

import com.example.theposts.retrofit.ApiService
import com.example.theposts.retrofit.Postdata
import javax.inject.Inject

class PostRepository @Inject constructor(private val apiService: ApiService) {
    suspend fun  getPosts(): List<Postdata> {
        return apiService.getPosts()
    }
}