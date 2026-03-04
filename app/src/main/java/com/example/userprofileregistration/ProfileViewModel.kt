package com.example.userprofileregistration

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.userprofileregistration.UserProfile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.collections.List

class ProfileViewModel(application: Application): AndroidViewModel(application) {
    private val repository : ProfileRepository

    val profilesLiveData = MutableLiveData<List<UserProfile>>()

    init {

        val dao = AppDatabase.getDatabase(application).userDao()
        repository= ProfileRepository(dao)
        loadNotesFromViewModel()
    }

    fun loadNotesFromViewModel() {
        viewModelScope.launch(Dispatchers.IO) {
            val notes =repository.getAllProfilesFromRe()
            withContext(Dispatchers.Main){
                profilesLiveData.value=notes
            }
        }
    }

    fun insertFromViewModel(profile: UserProfile){
        viewModelScope.launch(Dispatchers.IO){
            repository.insert(profile)
            loadNotesFromViewModel()
        }

    }
    fun updateFromViewModel(profile: UserProfile){
        viewModelScope.launch(Dispatchers.IO) {
            repository.update(profile)
            loadNotesFromViewModel()
        }

    }
    fun deleteFromViewModel(profile: UserProfile){
        viewModelScope.launch(Dispatchers.IO) {
            repository.delete(profile)
            loadNotesFromViewModel()
        }
    }

}














