package mm.com.wave.intern.typicodeapi.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import mm.com.wave.intern.typicodeapi.model.Post
import mm.com.wave.intern.typicodeapi.repo.TypicodeRepo
import javax.inject.Inject


@HiltViewModel
class PostListViewModel @Inject constructor (private val repo: TypicodeRepo) : ViewModel(){

    private val _posts = MutableStateFlow<List<Post>>(emptyList())  // Emit at VM and collect at Screen
    val post: StateFlow<List<Post>> get() = _posts

    init {
        getPosts()
    }
    private fun getPosts() {
        viewModelScope.launch {
            val data = repo.getPosts()
            _posts.value = data
        }
    }

}