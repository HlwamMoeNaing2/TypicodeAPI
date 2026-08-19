package mm.com.wave.intern.typicodeapi.repo

import mm.com.wave.intern.typicodeapi.data.TypicodeService
import mm.com.wave.intern.typicodeapi.model.Post
import javax.inject.Inject


class TypicodeRepo @Inject constructor(private val apiService:TypicodeService) {
    suspend fun getPosts(): List<Post> {
        val data = apiService.getPosts()
        return data
    }

//    suspend fun getPostDetail(id: Int): Post {
//        return apiService.getPostById(id)
//    }

}
