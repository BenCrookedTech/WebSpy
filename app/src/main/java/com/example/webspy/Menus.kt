package com.example.webspy

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp



@Composable
fun ChatAreaMenu(
    expanded: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier) {
    Box(modifier = Modifier.padding(16.dp),
        contentAlignment = Alignment.TopEnd){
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
fun UpdateScreenMenu(expanded: Boolean,
                     onDismiss: ()-> Unit) {
    Box(modifier = Modifier.padding(16.dp), contentAlignment = Alignment.TopEnd){
        DropdownMenu(expanded = expanded,
            onDismissRequest = onDismiss) {
            DropdownMenuItem(
                text = {
                    Text(text = "Create Channel")
                },
                onClick = {}
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Status privacy")
                },
                onClick = {}
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Starred")
                },
                onClick = {}
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Settings")
                },
                onClick = {}
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Switch accounts")
                },
                onClick = {}
            )
        }

    }

}

@Composable
fun CommunitiesScreenMenu(expanded: Boolean,
                     onDismiss: ()-> Unit) {
    Box(modifier = Modifier.padding(16.dp), contentAlignment = Alignment.TopEnd){
        DropdownMenu(expanded = expanded,
            onDismissRequest = onDismiss) {
            DropdownMenuItem(
                text = {
                    Text(text = "Settings")
                },
                onClick = {}
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Switch accounts")
                },
                onClick = {}
            )
        }

    }

}
@Composable
fun CallsScreenMenu(expanded: Boolean,
                     onDismiss: ()-> Unit) {
    Box(modifier = Modifier.padding(16.dp), contentAlignment = Alignment.TopEnd){
        DropdownMenu(expanded = expanded,
            onDismissRequest = onDismiss) {
            DropdownMenuItem(
                text = {
                    Text(text = "Clear call log")
                },
                onClick = {}
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Scheduled calls")
                },
                onClick = {}
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Settings")
                },
                onClick = {}
            )
            DropdownMenuItem(
                text = {
                    Text(text = "Switch accounts")
                },
                onClick = {}
            )
        }

    }

}