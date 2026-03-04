package com.example.userprofileregistration

import android.provider.ContactsContract

class ProfileRepository(private val userDao: UserDao) {

    suspend fun getAllProfilesFromRe(): List<UserProfile> {
        return userDao.getAllProfiles()
    }

    suspend fun insert(profile: UserProfile) {
        userDao.insert(profile)
    }
    suspend fun update(profile: UserProfile) {
        userDao.update(profile)
    }
    suspend fun delete(profile: UserProfile) {
        userDao.delete(profile)
    }


}

