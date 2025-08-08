package com.example.test_ads.di

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GlobalEventBus @Inject constructor() {
    private val _events = MutableSharedFlow<AddTimestampEvent>(replay = 0, extraBufferCapacity = 1)
    val events: SharedFlow<AddTimestampEvent> = _events.asSharedFlow()

    suspend fun publish(eventValue: Long) {
        _events.emit(AddTimestampEvent(eventValue))
    }
}