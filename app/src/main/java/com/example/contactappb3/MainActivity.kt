package com.example.contactappb3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.contactappb3.ui.screens.HomeScreen
import com.example.contactappb3.ui.screens.nav.NavApp
import com.example.contactappb3.ui.theme.ContactAppB3Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactAppB3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavApp()
                }
            }
        }
    }
}

