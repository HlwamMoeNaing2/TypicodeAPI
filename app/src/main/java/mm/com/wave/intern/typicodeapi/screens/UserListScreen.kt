package mm.com.wave.intern.typicodeapi.screens

import android.widget.TextView
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mm.com.wave.intern.typicodeapi.data.ApiClient
import mm.com.wave.intern.typicodeapi.model.UserModel
import mm.com.wave.intern.typicodeapi.repo.UserRepo
import mm.com.wave.intern.typicodeapi.ui.theme.TypicodeAPITheme

@Composable
fun UserListScreen(modifier: Modifier = Modifier) {


    val apiClient  = ApiClient


    val repo = UserRepo(apiClient)


    val viewModel = remember { UserListViewModel(repo) }




    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            viewModel.isLoading -> {
                CircularProgressIndicator()
            }

            viewModel.errorMessage != null -> {
                Text(text = viewModel.errorMessage ?: "")
            }

            else -> {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(viewModel.users) { user ->
                        UserItem(user = user)
                        HorizontalDivider()
                    }
                }
            }
        }

    }
}

@Composable
private fun UserItem(user: UserModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = user.username,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = user.email)
        Text(text = user.phone)
    }
}


//Just Preview
@Preview(showBackground = true)
@Composable
private fun UserItemPreview() {
    TypicodeAPITheme {
        UserItem(
            user = UserModel(
                username = "Bret",
                email = "Sincere@april.biz",
                phone = "1-770-736-8031 x56442"
            )
        )
    }
}

/**
 * Container or ViewGroup
 * View Group -> Box ( stack ) , Column ( vertical position ) , Row ( horizontal position ) , List
 * Widgets or View
 * Views -> TextView , Button and custom widget
 *
 * Day 2
 * How UI render ( drawing or composition )
 * What is state
 * What is side effect
 * How related State , UI rendering ( re-drawing / recomposition) and side effect
 * What is Reactive Programming
 *
 * DI
 *
 *
 */
