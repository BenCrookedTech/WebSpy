package com.example.webspy

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatAreaTopBar(
    expanded: Boolean,
    onDismiss: () -> Unit,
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
    ChatAreaMenu(
        expanded = expanded,
        onDismiss = onDismiss,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdatesTopAppBar(modifier: Modifier = Modifier,
                     expanded: Boolean,
                     onDismiss: () -> Unit,
                     threeDots: () -> Unit) {
    TopAppBar(title = {
        Text(text = "Updates",
            style = MaterialTheme.typography.headlineSmall)
    },
        actions = {
            IconButton(onClick = threeDots) {
                Icon(painter = painterResource(id = R.drawable.three_dots), contentDescription = "Three dots menu")
            }
            IconButton(onClick = {  }) {
                Icon(imageVector = Icons.Default.Search, contentDescription = "Search button")
            }
        })

    UpdateScreenMenu(expanded = expanded,
        onDismiss = onDismiss)

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CallsTopAppBar(modifier: Modifier = Modifier,
                     expanded: Boolean,
                     onDismiss: () -> Unit,
                     threeDots: () -> Unit) {
    TopAppBar(title = {
        Text(text = "Calls",
            style = MaterialTheme.typography.headlineSmall)
    },
        actions = {
            IconButton(onClick = threeDots) {
                Icon(painter = painterResource(id = R.drawable.three_dots), contentDescription = "Three dots menu")
            }
            IconButton(onClick = {  }) {
                Icon(imageVector = Icons.Default.Search, contentDescription = "Search button")
            }
        })

    CallsScreenMenu(expanded = expanded,
        onDismiss = onDismiss)

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunitiesTopAppBar(modifier: Modifier = Modifier,
                     expanded: Boolean,
                     onDismiss: () -> Unit,
                     threeDots: () -> Unit) {
    TopAppBar(title = {
        Text(text = "Communities",
            style = MaterialTheme.typography.headlineSmall)
    },
        actions = {
            IconButton(onClick = threeDots) {
                Icon(painter = painterResource(id = R.drawable.three_dots), contentDescription = "Three dots menu")
            }
        })

    CommunitiesScreenMenu(expanded = expanded,
        onDismiss = onDismiss)
}