package com.example.test_ads.ui.mainview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_ads.di.AddTimestampEvent
import com.example.test_ads.di.GlobalEventBus
import com.example.test_ads.di.MainUiState
import com.example.test_ads.di.TimestampListItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val eventBus: GlobalEventBus
) : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            eventBus.events.collect { timestampEvent: AddTimestampEvent ->
                val newItem = TimestampListItem(timestampEvent.value)

                _uiState.update { currentState ->
                    currentState.copy(
                        timestampItems = listOf(newItem) + currentState.timestampItems
                    )
                }
            }
        }
    }

    fun sendTimestampEvent() {
        val currentTimestamp = System.currentTimeMillis()
        viewModelScope.launch {
            eventBus.publish(currentTimestamp)
        }
    }
}