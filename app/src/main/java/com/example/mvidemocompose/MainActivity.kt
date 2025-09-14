package com.example.mvidemocompose
import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.mvidemocompose.itemlist.PostScreen
import com.example.mvidemocompose.itemlist.PostViewModel
import com.example.mvidemocompose.itemlist.PostViewState

class MainActivity : ComponentActivity() {
    private val counterViewModel: CounterViewModel by viewModels()
    private val postViewModel: PostViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            //CounterScreen(counterViewModel)
            PostScreen(
                postViewModel,
                onNavigateToDetail = {postId->
                    Log.d("NAVIGATION", "Navigate to Post Detail: $postId")
                }
            )
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun CounterScreen(viewModel: CounterViewModel) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        content = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(text = "Count: ${state.count}", style = MaterialTheme.typography.headlineLarge)

                Row {
                    Button(onClick = { viewModel.handleIntent(CounterIntent.Increment) }) {
                        Text("+")
                    }
                    Button(onClick = { viewModel.handleIntent(CounterIntent.Decrement) }) {
                        Text("-")
                    }
                    Button(onClick = { viewModel.handleIntent(CounterIntent.Reset) }) {
                        Text("Reset")
                    }
                }
            }
        }
    )
}
