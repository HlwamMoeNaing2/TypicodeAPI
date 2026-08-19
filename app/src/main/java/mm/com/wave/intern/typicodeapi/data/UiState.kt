package mm.com.wave.intern.typicodeapi.data

sealed class UiState<out T> {
    data object Idle : UiState<Nothing>()
    data object Loading : UiState<Nothing>()
    data class Success<T>(
        val data: T
    ) : UiState<T>()

    data class Error(
        val message: String,
        val throwable: Throwable? = null
    ) : UiState<Nothing>()
}

// sudo

/*
Seal is use to just wrapping for upcoming data state
val wrapPosts = UiState<Post>
when(wrapPosts){
    isIdle -> Do Idle
    isLoading -> Do Loading
    isSuccess -> Do Sucess
    isError -> Do Error
}
 */

