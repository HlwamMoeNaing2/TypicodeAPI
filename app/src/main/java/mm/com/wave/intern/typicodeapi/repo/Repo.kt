package mm.com.wave.intern.typicodeapi.repo

import mm.com.wave.intern.typicodeapi.data.ApiClient
import mm.com.wave.intern.typicodeapi.model.UserModel
import org.json.JSONArray

class UserRepo(private val apiService:ApiClient) {
    fun getUsers(): List<UserModel> {
        val response = ApiClient.get("users")
        return parseUsers(response)
    }

    private fun parseUsers(json: String): List<UserModel> {
        val users = mutableListOf<UserModel>()
        val jsonArray = JSONArray(json)

        for (i in 0 until jsonArray.length()) {
            val userJson = jsonArray.getJSONObject(i)
            users += UserModel(
                username = userJson.getString("username"),
                email = userJson.getString("email"),
                phone = userJson.getString("phone")
            )
        }

        return users
    }
}
