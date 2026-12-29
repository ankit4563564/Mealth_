package com.mealth.app

import com.mealth.app.feature.home.HomeUiState
import com.mealth.app.navigation.MealthTab
import org.junit.Assert.assertEquals
import org.junit.Test

class UiStateTest {
    @Test
    fun canonical_navigation_has_four_tabs() {
        assertEquals(4, MealthTab.entries.size)
    }

    @Test
    fun home_ui_state_distinguishes_empty_and_error() {
        val empty: HomeUiState = HomeUiState.Empty
        val err: HomeUiState = HomeUiState.Error("Network unavailable")
        assertEquals(HomeUiState.Empty, empty)
        assertEquals("Network unavailable", (err as HomeUiState.Error).message)
    }
}
