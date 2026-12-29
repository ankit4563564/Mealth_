package com.mealth.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.mealth.app.core.ui.theme.MealthTheme
import com.mealth.app.feature.onboarding.WelcomeScreen
import com.mealth.app.navigation.MealthMainShell

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MealthTheme {
                var showShell by rememberSaveable { mutableStateOf(false) }
                if (showShell) {
                    MealthMainShell()
                } else {
                    WelcomeScreen(onContinue = { showShell = true })
                }
            }
        }
    }
}
