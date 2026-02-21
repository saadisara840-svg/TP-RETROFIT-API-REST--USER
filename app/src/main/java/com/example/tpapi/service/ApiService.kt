package com.example.tpapi.service

import com.example.tpapi.model.Users
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("users")
    suspend fun getUsers(): List<Users>

    @GET("users/{id}")
    suspend fun getUsersById(@Path("id") id: Int): Users

}