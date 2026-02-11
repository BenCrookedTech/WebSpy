package com.example.webspy

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.webspy.ui.theme.WebSpyTheme

class ScanQRCode : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WebSpyTheme {
                Scaffold(
                    topBar = {
                        TitleBar1()
                    },
                    modifier = Modifier.fillMaxSize()) {innerPadding->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        QRCodeScreen()
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TitleBar1() {

    val context = LocalContext.current

    TopAppBar(
        title = {
            Text(text = "Scan QR Code")
        },

        navigationIcon = {
            IconButton(onClick = {
                val intent = Intent(context, MainActivity::class.java).apply {  }
                context.startActivity(intent)
            }) {
                Icon(imageVector = Icons.AutoMirrored.Default.ArrowBack, contentDescription = "Go back to main activity")
            }
        }
    )
}

@Composable
fun QRCodeScreen() {
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text(text = "Scan to Pair",
            style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
//        Image( contentDescription = "QR Code for pairing", )
    }
}