package com.example.webspy

import android.R.id.title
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.stylusHoverIcon
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat.startActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.webspy.ui.theme.WebSpyTheme
import com.google.android.datatransport.runtime.Destination
import java.util.Locale
import java.util.Locale.getDefault

class ChatArea : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            WebSpyTheme {
                var expanded by remember { mutableStateOf(false) }
                val navController = rememberNavController()
                Scaffold(
                    bottomBar = {
                        ChatAreaBottomBar(
                            navController = navController
                        )
                    },
                    modifier = Modifier.fillMaxSize()) {innerPadding->

                    NavHost(
                        navController = navController,
                        startDestination = "chats",
                        modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
                    ){
                        composable("chats"){ChatAreaScreen()}
                        composable ("updates"){UpdateScreen()}
                        composable("communi'e"){CommunitiesScreen()}
                        composable("calls"){  CallScreen()}
                    }
                }
            }
        }

    }
}


@Composable
fun ChatAreaScreen(modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            ChatAreaTopBar(
                expanded = expanded,
                onDismiss = { expanded = false },
                threeDots = {expanded = true},
            )
        }
    ) {chatScreenPadding->
        Column(modifier = Modifier.padding(chatScreenPadding)) {

        }
    }

}



@Composable
fun ChatAreaBottomBar(navController: NavController) {

    val items = listOf("Chats", "Updates", "Communi'e", "Calls")
    var selectedItems by rememberSaveable { mutableIntStateOf(0) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route



    val selectedTabIndex = when (currentRoute){
        "chats" -> 0
        "updates"->1
        "communi'e"->2
        "calls"->3
        else -> 0
    }


    Column {
        TabRow(selectedTabIndex = selectedTabIndex,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
            indicator = {tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                    color = MaterialTheme.colorScheme.primary
                )
            }) {
            items.forEachIndexed { index, string ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = {
                        navController.navigate(string.lowercase(getDefault())){
                            popUpTo(navController.graph.startDestinationId){
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    text = {
                        Text(text = string, style = MaterialTheme.typography.labelMedium)
                    },
                    icon = {
                        Icon(
                            painter = when(string){
                                "Chats" -> painterResource(id = R.drawable.chat)
                                "Updates" -> painterResource(id = R.drawable.updates)
                                "Communi'e" -> painterResource(id = R.drawable.people)
                                else -> painterResource(id = R.drawable.telephone)
                            },
                            contentDescription = string,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                )
            }

        }
    }
}

@Composable
fun UpdateScreen(modifier: Modifier = Modifier) {

    var expanded by remember { mutableStateOf(false) }

    Scaffold(

        floatingActionButton = {

        },
        topBar = {
            UpdatesTopAppBar(
                expanded = expanded,
                onDismiss = { expanded = false },
                threeDots = { expanded = false }
            )
        },
        modifier = Modifier.fillMaxSize()) {innerPadding->
        Column(modifier = Modifier.padding(innerPadding)) {

        }
    }
}

@Composable
fun CommunitiesScreen(modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    Scaffold(topBar = {
        CommunitiesTopAppBar(
            expanded = expanded,
            onDismiss = { expanded = false },
            threeDots = { expanded = false }
        )
    }) {innerPadding->
        Column(modifier = Modifier.padding(innerPadding)) {

        }
    }
}

@Composable
fun CallScreen(modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }

    Scaffold(topBar = {
        CallsTopAppBar(
            expanded = expanded,
            onDismiss = { expanded = false },
            threeDots = { expanded = false }
        )
    }) {innerPadding->
        Column(modifier = Modifier.padding(innerPadding)) {

        }
    }
}