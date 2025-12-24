package com.zestartech.aicaltracker.domain

import kotlin.time.Instant

data class User(
    val id: String,                     // Unique user identifier
    val email: String,                  // Email address
    val createdAt: Instant              // Account creation time
)