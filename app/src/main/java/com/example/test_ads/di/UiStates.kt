package com.example.test_ads.di

data class MainUiState(val timestampItems: List<TimestampListItem> = emptyList())
data class ContentUiState(val timestampItems: List<TimestampListItem> = emptyList())
data class SubContentUiState(val timestampItems: List<TimestampListItem> = emptyList())
data class DrawerUiState(val timestampItems: List<TimestampListItem> = emptyList())
