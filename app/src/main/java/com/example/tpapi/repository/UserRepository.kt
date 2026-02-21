package com.example.tpapi.repository

import com.example.tpapi.model.Users
import com.example.tpapi.service.RetrofitInstanse

class UserRepository {
    private val apiService = RetrofitInstanse.instance

    suspend fun getUsers(): List<Users> {
        return try {
            val users = apiService.getUsers()
            println("Users fetched: ${users.size}") // debug
            users
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    suspend fun getUserById(userId: Int): Users? {
        return try {
            apiService.getUsers().find { it.id == userId }
        } catch (e: Exception) {
            null
        }
    }
}
