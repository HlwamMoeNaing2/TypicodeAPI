package mm.com.wave.intern.typicodeapi.screens

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import mm.com.wave.intern.typicodeapi.data.UiState
import mm.com.wave.intern.typicodeapi.model.Post
import mm.com.wave.intern.typicodeapi.ui.theme.TypicodeAPITheme

@Composable
fun PostListScreen(
   viewModel: PostListViewModel = hiltViewModel()
) {

    val posts by viewModel.post.collectAsStateWithLifecycle()


    when(posts){
        is UiState.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                val errorMessage = (posts as UiState.Error).message
                Text(errorMessage)
            }
        }

        UiState.Idle -> Unit
        UiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is UiState.Success -> {
            val posts = (posts as UiState.Success).data
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(posts) { post ->
                        PostCard(post){
                            //  controller.navigate(ScreenRoutes.PostDetail.createRouteForDetail(post.id))
                        }
                    }
                }

            }
        }
    }

   /*
   old
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(posts) { post ->
                PostCard(post){
                  //  controller.navigate(ScreenRoutes.PostDetail.createRouteForDetail(post.id))
                }
            }
        }

    }
    */
}


@Composable
fun PostCard(post: Post, onClick:()-> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable{
                onClick()
            },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),

        ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {

            Text(
                text = post.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = post.body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


@Preview(showBackground = true, showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Composable
fun PostDetailPreview() {
    val samplePost = Post(
        userId = 1,
        id = 2,
        title = "qui est esse",
        body = "est rerum tempore vitae sequi sint nihil reprehenderit. " +
                "dolor beatae ea dolores neque ea illum odio provident.",
    )
    TypicodeAPITheme {
        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
            PostCard(post = samplePost) {

            }
        }

    }
}