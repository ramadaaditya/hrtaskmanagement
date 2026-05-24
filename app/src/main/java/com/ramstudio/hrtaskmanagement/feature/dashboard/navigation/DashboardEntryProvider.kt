package com.ramstudio.hrtaskmanagement.feature.dashboard.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.ramstudio.hrtaskmanagement.core.navigation.Navigator
import com.ramstudio.hrtaskmanagement.core.navigation.ScreenRoute

fun EntryProviderScope<NavKey>.dashboardEntry(navigator: Navigator) {
    entry<ScreenRoute.SignInNavKey> {

    }

}