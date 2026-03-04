package com.example.userprofileregistration

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface UserDao {

    @Insert
     fun insert(profile: UserProfile)

    @Update
     fun update(profile: UserProfile)

    @Delete
     fun delete(profile: UserProfile)

    @Query("SELECT * FROM profiles")
    fun getAllProfiles():List<UserProfile>


}