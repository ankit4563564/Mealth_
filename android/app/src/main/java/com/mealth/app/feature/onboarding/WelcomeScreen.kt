package com.mealth.app.feature.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.mealth.app.core.ui.components.MealthCard
import com.mealth.app.core.ui.components.MealthPrimaryButton
import com.mealth.app.core.ui.theme.MealthSpacing
import com.mealth.app.core.ui.theme.MealthTheme

@Composable
fun WelcomeScreen(onContinue: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(MealthSpacing.xl),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = "Mealth",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Spacer(modifier = Modifier.height(MealthSpacing.sm))
            Text(
                text = "Organise your family's medical records with clarity and privacy.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(modifier = Modifier.height(MealthSpacing.xl))
            MealthCard {
                Text(
                    text = "Foundation Preview (M1)",
                    style = MaterialTheme.typography.titleMedium,
                )
                Spacer(modifier = Modifier.height(MealthSpacing.xs))
                Text(
                    text = "Authentication, family vaults, and document intelligence will be enabled in upcoming milestones.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(modifier = Modifier.height(MealthSpacing.xl))
            MealthPrimaryButton(
                text = "Explore App Shell",
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WelcomeScreenPreview() {
    MealthTheme {
        WelcomeScreen(onContinue = {})
    }
}
