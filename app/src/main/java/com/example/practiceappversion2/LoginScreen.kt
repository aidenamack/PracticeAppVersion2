package com.example.practiceappversion2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


@Composable
fun LoginScreen(modifier: Modifier = Modifier.Companion, viewModel: AuthViewModel) {
    //variables used in a login example -- would be used in following code
    val isAuthenticated by viewModel.isAuthenticated.collectAsState()
    val email by viewModel.userEmail.collectAsState("")
    var password by remember { mutableStateOf("") }
    Column (
        modifier = Modifier.fillMaxSize().background(color = Color.Red),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        TextField(
            value = "apple",
            modifier = Modifier.padding(top = 0.dp),
            onValueChange = {}
        )
        TextField(
            value = "banana",
            onValueChange = {}
        )
        Button(
            onClick = {}
        ) {
            Text("Sign In")
        }
    }
}