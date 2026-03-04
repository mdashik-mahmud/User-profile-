package com.example.userprofileregistration

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class UserProfile(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val address: String,
    val phone: String,
    val nom: String,
    val gmail: String,
    val designation: String
)