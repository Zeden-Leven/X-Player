/**
 * Convx Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.convx.music

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import com.convx.music.constants.ListenTogetherInTopBarKey
import com.convx.music.constants.LocalOnlyModeKey
import com.convx.music.constants.HiddenNavigationRoutesKey
import com.convx.music.ui.screens.Screens
import com.convx.music.utils.rememberPreference

/** Whether the app runs on device files only. Provided once at the root; screens read this instead of the preference. */
val LocalLocalOnlyMode = androidx.compose.runtime.staticCompositionLocalOf { false }

/** Destinations shown by the app's navigation bars. */
@Stable
class AppNavItems(
    val listenTogetherInTopBar: Boolean,
    val localOnlyMode: Boolean,
    val navigationItems: List<Screens>,
    val floatingNavigationItems: List<Screens>,
)

@Composable
fun rememberAppNavItems(): AppNavItems {
    // Always run completely offline on device files only.
    val localOnlyMode = true
    val navigationItems = remember { listOf(Screens.Songs, Screens.Search) }
    val floatingNavigationItems = navigationItems
    return remember(navigationItems, floatingNavigationItems) {
        AppNavItems(
            listenTogetherInTopBar = false,
            localOnlyMode = localOnlyMode,
            navigationItems = navigationItems,
            floatingNavigationItems = floatingNavigationItems,
        )
    }
}
