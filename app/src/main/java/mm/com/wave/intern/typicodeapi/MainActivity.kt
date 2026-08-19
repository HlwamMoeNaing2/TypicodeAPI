package mm.com.wave.intern.typicodeapi

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dagger.hilt.android.AndroidEntryPoint
import mm.com.wave.intern.typicodeapi.screens.PostListScreen
import mm.com.wave.intern.typicodeapi.screens.UserListScreen
import mm.com.wave.intern.typicodeapi.ui.theme.TypicodeAPITheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TypicodeAPITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val test = innerPadding
                  //  UserListScreen(modifier = Modifier.padding(innerPadding))
                    PostListScreen()
                }
            }
        }

    }

    override fun onResume() {
        super.onResume()
        Log.d("#lifeCyc", "onResume: ")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("#lifeCyc", "onDestroy: ")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TypicodeAPITheme {
        Greeting("Android")
    }
}





