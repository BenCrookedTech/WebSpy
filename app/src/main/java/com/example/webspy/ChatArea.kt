package com.example.webspy

import android.content.Intent
import android.graphics.pdf.content.PdfPageGotoLinkContent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat.startActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.webspy.ui.theme.WebSpyTheme
import com.google.android.datatransport.runtime.Destination

class ChatArea : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            WebSpyTheme {

                val navController = rememberNavController()
                Scaffold(
                    topBar = {
                        ChatAreaTopBar(
                            threeDots = TODO(),
                            modifier = TODO()
                        )
                    },
                    bottomBar = {
                        ChatAreaBottomBar(
                            navController = navController
                        )
                    },
                    modifier = Modifier.fillMaxSize()) {innerPadding->
                    ChatAreaScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatAreaTopBar(
    threeDots: () -> Unit,
    modifier: Modifier = Modifier) {
    TopAppBar(
        title = {
            Text(text = "WhatsApp",
                style = MaterialTheme.typography.headlineSmall)
        },
        actions = {
            IconButton(onClick = threeDots) {
                Icon(painter = painterResource(id = R.drawable.three_dots), contentDescription = "Three dots")
            }
        },
    )
}
@Composable
fun ChatAreaScreen(modifier: Modifier = Modifier) {
    Column(modifier = Modifier.fillMaxSize()) {
        
    }
}

@Composable
fun ChatAreaMenu(
    expanded: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier) {
    Box(modifier = Modifier.padding(16.dp)){
        DropdownMenu(expanded = expanded,
            onDismissRequest = onDismiss) {
            DropdownMenuItem(
                text = {
                    Text(text = "New group")
                },
                onClick = {},
            )
            DropdownMenuItem(
                text = {
                    Text(text = "New broadcast")
                },
                onClick = {},
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Linked devices")
                },
                onClick = {},
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Read all")
                },
                onClick = {},
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Settings")
                },
                onClick = {},
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Switch accounts")
                },
                onClick = {},
            )
        }
    }
}

@Composable
fun ChatAreaBottomBar(navController: NavController) {

    val items = listOf("Chats", "Updates", "Communities", "Calls")
    var selectedItems by rememberSaveable { mutableIntStateOf(0) }

    var context = LocalContext.current


    NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
        items.forEachIndexed { index, string ->
            NavigationBarItem(
                selected = selectedItems == index,
                onClick = {
                    selectedItems = index
                    when(string){
                        "Chats" -> {
                            val chatIntent = Intent(context, ChatArea::class.java)
                            context.startActivity(chatIntent)
                        }
                        "Updates" -> {
                            val updatesIntent = Intent(context, Updates::class.java)
                            context.startActivity(updatesIntent)
                        }
                        "Communities" -> {
                            val communitiesIntent = Intent(context, Communities::class.java)
                            context.startActivity(communitiesIntent)

                        }
                        "Calls" -> {
                            val callsIntent = Intent(context, Calls::class.java)
                            context.startActivity(callsIntent)
                        }
                    }
                },
                label = {Text(string)},
                icon = {
                    Icon(
                        painter = when(string){
                            "Chats" -> painterResource(id = R.drawable.chat)
                            "Updates" -> painterResource(id = R.drawable.updates)
                            "Communities" -> painterResource(id = R.drawable.people)
                            else -> painterResource(id = R.drawable.telephone)
                        },
                        contentDescription = string
                    )
                }
            )
        }
    }
}