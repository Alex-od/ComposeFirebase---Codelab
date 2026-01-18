package ua.danich.composefirebasecodelab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import ua.danich.composefirebasecodelab.auth.AuthViewModel
import ua.danich.composefirebasecodelab.auth.HomeScreen
import ua.danich.composefirebasecodelab.auth.LoginScreen
import ua.danich.composefirebasecodelab.auth.SignUpScreen
import ua.danich.composefirebasecodelab.ui.theme.ComposeFirebaseCodelabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeFirebaseCodelabTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AuthNavigation()
                }
            }
        }
    }
}

@Composable
fun AuthNavigation(
    viewModel: AuthViewModel = viewModel()
) {
    var showSignUp by remember { mutableStateOf(false) }
    val uiState by viewModel.uiState.collectAsState()
    
    when {
        uiState.isSignedIn -> {
            HomeScreen()
        }
        showSignUp -> {
            SignUpScreen(
                onSignInClick = { showSignUp = false }
            )
        }
        else -> {
            LoginScreen(
                onSignUpClick = { showSignUp = true }
            )
        }
    }
}