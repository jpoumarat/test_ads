package com.example.test_ads.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.test_ads.ui.drawer.Drawer
import com.example.test_ads.ui.mainview.MainScreen
import com.example.test_ads.ui.theme.Test_adsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Test_adsTheme {
                val scrollState = rememberScrollState()
                Row(modifier = Modifier
                    .horizontalScroll(scrollState)
                    .windowInsetsPadding(WindowInsets.statusBars),
                    verticalAlignment = Alignment.Top) {
                    MainScreen(modifier = Modifier.width(200.dp))
                    MainScreen(modifier = Modifier.width(200.dp))
                }
                Drawer()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}