package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                MessageOnClickApp()
            }
        }
    }
}

@Composable
fun MessageOnClickApp() {
    var messageVisible by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = { messageVisible = true }) {
                Text("Click Me", color = Color.White)
            }

            if (messageVisible) {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "This is Group 15. Message Display App Mini Project.",
                    fontSize = 18.sp,
                    color = Color(0xFF1E88E5), // Blue
                    lineHeight = 28.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Team member names and Roll No.:",
                    fontSize = 20.sp,
                    color = Color(0xFFD81B60) // Pink
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text("Chithra - 22BTCS163", color = Color(0xFF43A047))   // Green
                Text("Karthik - 22BTCS164", color = Color(0xFF6D4C41))   // Brown
                Text("Amar - 22BTCS161", color = Color(0xFF1E88E5))      // Blue
                Text("Prashanth - 22BTCS162", color = Color(0xFF00897B)) // Teal
            }
        }
    }
}
