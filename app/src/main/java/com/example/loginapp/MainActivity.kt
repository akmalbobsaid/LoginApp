package com.bobsaid.loginapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.bobsaid.loginapp.data.AppDatabase
import com.bobsaid.loginapp.data.UserRepository
import com.bobsaid.loginapp.ui.LoginScreen
import com.bobsaid.loginapp.ui.LoginViewModel
import com.bobsaid.loginapp.ui.LoginViewModelFactory
import com.bobsaid.loginapp.ui.theme.LoginAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(this)
        val repository = UserRepository(database.userDao())
        val factory = LoginViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[LoginViewModel::class.java]

        viewModel.seedUser()

        enableEdgeToEdge()
        setContent {
            LoginAppTheme {
                LoginScreen(viewModel = viewModel)
            }
        }
    }
}
