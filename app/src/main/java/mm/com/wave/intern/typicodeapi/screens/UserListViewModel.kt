package mm.com.wave.intern.typicodeapi.screens

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mm.com.wave.intern.typicodeapi.repo.UserRepo

class UserListViewModel (): ViewModel(){
   private val repo  = UserRepo()

    fun getUser(){
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = repo.getUsers()
                val firstValue = result[0]
                Log.d("#Result", "getUser : Name == ${firstValue.username} ")
            } catch (e: Exception) {
                Log.e("#Result", "getUser failed", e)
            }
        }
    }
}