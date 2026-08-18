package mm.com.wave.intern.typicodeapi.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
fun UserListScreen(modifier: Modifier = Modifier) {
    val mViewModel = UserListViewModel()
    mViewModel.getUser()
    Text("Hello")
}


