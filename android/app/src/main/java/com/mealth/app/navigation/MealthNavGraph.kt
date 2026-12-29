package com.mealth.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mealth.app.feature.home.HomeShellScreen

enum class MealthTab(val route: String, val label: String) {
    HOME("home", "Home"),
    VAULT("vault", "Vault"),
    ASK("ask", "Ask Mealth"),
    CARE("care", "Care"),
}

@Composable
fun MealthMainShell() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: MealthTab.HOME.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                MealthTab.entries.forEach { tab ->
                    val isSelected = currentRoute == tab.route
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(MealthTab.HOME.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = MealthNavIcons.iconFor(tab, selected = isSelected),
                                contentDescription = tab.label,
                            )
                        },
                        label = { Text(tab.label) },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MealthTab.HOME.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(MealthTab.HOME.route) {
                HomeShellScreen(
                    tabTitle = "Home",
                    emptyTitle = "No family records yet",
                    emptySubtitle = "Your family's verified medical documents and timelines will appear here.",
                )
            }
            composable(MealthTab.VAULT.route) {
                HomeShellScreen(
                    tabTitle = "Medical Vault",
                    emptyTitle = "Vault is empty",
                    emptySubtitle = "Secure PDF and image uploads will be enabled in M3.",
                )
            }
            composable(MealthTab.ASK.route) {
                HomeShellScreen(
                    tabTitle = "Ask Mealth",
                    emptyTitle = "Medical Memory",
                    emptySubtitle = "Evidence-backed retrieval over your family's records will be enabled in M6.",
                )
            }
            composable(MealthTab.CARE.route) {
                HomeShellScreen(
                    tabTitle = "Care",
                    emptyTitle = "Care Coordination",
                    emptySubtitle = "Medications, appointments, and family consent settings will appear here.",
                )
            }
        }
    }
}
