package com.ramstudio.hrtaskmanagement.feature.attendance.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.ramstudio.hrtaskmanagement.core.navigation.Navigator
import com.ramstudio.hrtaskmanagement.core.navigation.ScreenRoute

fun EntryProviderScope<NavKey>.attendanceEntryProvider(navigator: Navigator) {
    entry<ScreenRoute.SignInNavKey> {

    }

}