package com.example.jhora.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.platform.LocalContext
import com.example.jhora.ui.theme.JhoraTheme

import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import com.example.jhora.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JhoraApp(viewModel: GroceryViewModel) {
    var showAddDialog by remember { mutableStateOf(value = false) }
    var isDarkMode by remember { mutableStateOf(value = false) }
    val context = LocalContext.current

    JhoraTheme(darkTheme = isDarkMode) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { 
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                                contentDescription = null, 
                                modifier = Modifier.size(28.dp).padding(end = 8.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineMedium)
                        }
                    },
                    actions = {
                        IconButton(onClick = { isDarkMode = !isDarkMode }) {
                            Icon(
                                imageVector = if (isDarkMode) Icons.Default.ShoppingCart else Icons.Default.Info,
                                contentDescription = "Toggle Dark Mode"
                            )
                        }
                        IconButton(onClick = {
                            val listText = viewModel.getFormattedList()
                            ShareUtils.shareList(context, listText)
                        }) {
                            Icon(Icons.Default.Share, contentDescription = stringResource(R.string.share_list_content_description))
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.onBackground,
                        actionIconContentColor = MaterialTheme.colorScheme.primary
                    )
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { showAddDialog = true },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add_item_content_description))
                }
            }
        ) { innerPadding ->
            Surface(
                modifier = Modifier.padding(innerPadding),
                color = MaterialTheme.colorScheme.background
            ) {
                JhoraScreen(viewModel = viewModel)
            }
        }

        if (showAddDialog) {
            AddItemDialog(
                onDismiss = { showAddDialog = false },
                onConfirm = { input ->
                    viewModel.addItem(input)
                    showAddDialog = false
                },
            )
        }
    }
}