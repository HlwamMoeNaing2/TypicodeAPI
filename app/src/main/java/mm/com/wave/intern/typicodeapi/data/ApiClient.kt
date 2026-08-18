package mm.com.wave.intern.typicodeapi.data

import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

object ApiClient {
    val BASE_URL = "https://jsonplaceholder.typicode.com/"
    @Throws(Exception::class)
    fun get(endpoint: String): String {
        val url = URL(BASE_URL + endpoint)
        val connection = (url.openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 15_000
            readTimeout = 15_000
            doInput = true
            setRequestProperty("Accept", "application/json")
        }

        return try {
            val responseCode = connection.responseCode

            val stream = if (responseCode in 200..299) {
                connection.inputStream
            } else {
                connection.errorStream
            }

            BufferedReader(InputStreamReader(stream)).use { reader ->
                reader.readText()
            }
        } finally {
            connection.disconnect()
        }
    }
}