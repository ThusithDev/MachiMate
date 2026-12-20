package com.thusith.machimate.data.model

import com.google.firebase.Timestamp

data class User(
    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val town: String = "",
    val district: String = "",
    val workerType: String = "MASON", // MASON, ELECTRICIAN, CONTRACTOR, HELPER
    val ratingAvg: Double = 5.0,
    val totalRentals: Int = 0,
    val createdAt: Timestamp = Timestamp.now()
)