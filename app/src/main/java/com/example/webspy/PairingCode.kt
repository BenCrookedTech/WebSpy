package com.example.webspy

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.webspy.ui.theme.WebSpyTheme


class PairingCode : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WebSpyTheme {
                Scaffold(
                    topBar = {
                        TitleBar()
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Column(Modifier.padding(innerPadding)) {
                        DataFieldsForPairingCode()
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TitleBar() {

    val context = LocalContext.current

    TopAppBar(
        title = {
            Text(text = "Pairing Code")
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
fun DataFieldsForPairingCode() {
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ) {

        var pairingCode by remember { mutableStateOf("") }
        var phoneNumber by remember { mutableStateOf("") }
        //var isLoading by remember { mutableStateOf(false) }
        var isRequestLoading by remember { mutableStateOf(false) }
        var errorText by remember { mutableStateOf<String?>(null)}

        Text(text = "Start with country Code ex. +254"
            )

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            modifier = Modifier
                .padding(start = 16.dp, end = 16.dp)
                .fillMaxWidth(),
            label = {
                Text(text = "Phone number ")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Next
            ),
            singleLine = true,
            shape = RoundedCornerShape(50.dp)
        )

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {

            val handler = remember { android.os.Handler(android.os.Looper.getMainLooper()) }

            TextButton(
                onClick = {
                    isRequestLoading = true
                    pairingCode = ""
                    errorText = null

                    requestPairingCode(
                        baseUrl = "http://10.5.50.112:5000",
                        phone = phoneNumber.trim()
                    ) { code, err ->
                        handler.post {
                            isRequestLoading = false
                            if (err != null) {
                                errorText = err
                                return@post
                            }else{
                                if (code.isNullOrBlank()){
                                    errorText = "No code returned from the server"
                                }else{
                                    pairingCode = code
                                }
                            }
                        }
                    }
                },
                enabled = phoneNumber.length >= 10 && !isRequestLoading
            ) {
                if (isRequestLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(14.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Request code")
                }
            }

        }

        Spacer(modifier = Modifier.padding(24.dp))

        if (errorText != null){
            Text(text = errorText!!,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth())
        }

        Text(text = pairingCode,
            textAlign = TextAlign.Center)
    }

}
