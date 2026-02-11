package com.example.webspy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.webspy.ui.theme.WebSpyTheme

class Communities : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WebSpyTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {innerPadding ->
                    
                }
            }
        }
    }
}

@Composable
fun CommunitiesTopBar(modifier: Modifier = Modifier) {
    
}