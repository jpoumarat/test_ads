package com.example.test_ads.ui.contentview

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.test_ads.ui.components.AddButton
import com.example.test_ads.ui.subcontentview.SubContentScreen
import com.example.test_ads.ui.theme.Orange

@Composable
fun ContentScreen(modifier: Modifier = Modifier, viewModel: ContentViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    Scaffold(modifier = modifier,
        containerColor = Orange,
        floatingActionButton = {
            AddButton(onClick = { viewModel.sendTimestampEvent()
            })
        }) {
        Column {
            LazyColumn(modifier = Modifier.padding(it).heightIn(min = 200.dp, max = 200.dp)) {
                itemsIndexed(uiState.timestampItems) { index, timestampItem -> Text("${index+1} - ${timestampItem.timestamp}") }
            }
            SubContentScreen(modifier = Modifier.width(200.dp))
        }
    }
}