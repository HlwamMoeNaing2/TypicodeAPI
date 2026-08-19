package mm.com.wave.intern.typicodeapi.screens

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import mm.com.wave.intern.typicodeapi.model.UserModel
import mm.com.wave.intern.typicodeapi.repo.UserRepo

class UserListViewModel() : ViewModel() {

    private val repo = UserRepo()
    var users by mutableStateOf<List<UserModel>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        getUsers()
    }

    fun getUsers() {
        viewModelScope.launch{
            try {
                isLoading = true
                errorMessage = null
                users = withContext(Dispatchers.IO) {
                    repo.getUsers()
                }
            } catch (e: Exception) {
                Log.e("#Result", "getUsers failed", e)
                errorMessage = e.message ?: "Failed to load users"
            } finally {
                isLoading = false
            }
        }
    }
}
