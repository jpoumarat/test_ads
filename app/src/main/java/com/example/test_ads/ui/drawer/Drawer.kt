package com.example.test_ads.ui.drawer

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.test_ads.ui.components.AddButton
import com.example.test_ads.ui.theme.Green

@Composable
fun Drawer(modifier: Modifier = Modifier, viewModel: DrawerViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    ModalNavigationDrawer(
        modifier = Modifier.width(130.dp)
        .windowInsetsPadding(WindowInsets.statusBars),
        drawerState = rememberDrawerState(DrawerValue.Closed),
        drawerContent = {
            ModalDrawerSheet {
                Scaffold(modifier = modifier,
                    containerColor = Green,
                    floatingActionButton = {
                        AddButton(onClick = {
                            viewModel.sendTimestampEvent()
                        })
                    }) {
                    LazyColumn(modifier = Modifier.padding(it).heightIn(min = 200.dp)) {
                        itemsIndexed(uiState.timestampItems) { index, timestampItem -> Text("${index+1} - ${timestampItem.timestamp}") }
                    }
                }
            }
        }, content = {}
    )
}