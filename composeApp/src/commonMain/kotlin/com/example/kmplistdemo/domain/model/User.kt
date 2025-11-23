package com.example.kmplistdemo.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val userId: Long,
    val userName: String,
    val profileUrl: String,
    val fullName: String,
    val email: String,
    val about: String
)