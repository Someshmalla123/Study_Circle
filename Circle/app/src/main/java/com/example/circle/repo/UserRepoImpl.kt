package com.example.circle.repo

import com.example.circle.model.UserModel

class UserRepoImpl : UserRepo {
    private val users = mutableMapOf<String, UserModel>()

    override fun login(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    ) {
        if (email.isNotBlank() && password.isNotBlank()) {
            callback(true, "Login successful")
        } else {
            callback(false, "Invalid email or password")
        }
    }

    override fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String) -> Unit
    ) {
        if (email.isNotBlank() && password.isNotBlank()) {
            val userId = "user_${users.size + 1}"
            callback(true, "Registration successful", userId)
        } else {
            callback(false, "Invalid registration details", "")
        }
    }

    override fun addUserToDatabase(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        users[userId] = model
        callback(true, "User added successfully")
    }

    override fun getUserById(
        userId: String,
        callback: (Boolean, UserModel?) -> Unit
    ) {
        val user = users[userId]
        callback(user != null, user)
    }
}
