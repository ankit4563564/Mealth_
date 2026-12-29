package com.mealth.app.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.mealth.app.core.ui.components.MealthEmptyState
import com.mealth.app.core.ui.theme.MealthSpacing
import com.mealth.app.core.ui.theme.MealthTheme

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data object Empty : HomeUiState
    data class Error(val message: String) : HomeUiState
}

@Composable
fun HomeShellScreen(
    tabTitle: String,
    emptyTitle: String,
    emptySubtitle: String,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(MealthSpacing.lg),
        verticalArrangement = Arrangement.spacedBy(MealthSpacing.lg),
    ) {
        Text(
            text = tabTitle,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        MealthEmptyState(
            title = emptyTitle,
            subtitle = emptySubtitle,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeShellPreview() {
    MealthTheme {
        HomeShellScreen(
            tabTitle = "Home",
            emptyTitle = "No family records yet",
            emptySubtitle = "Your family's verified medical documents and timelines will appear here.",
        )
    }
}
