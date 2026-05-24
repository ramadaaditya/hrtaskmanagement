package com.ramstudio.hrtaskmanagement.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface ScreenRoute : NavKey{
    @Serializable
    data object SignInNavKey : ScreenRoute

    @Serializable
    data object SignUp : ScreenRoute

    @Serializable
    data object Dashboard : ScreenRoute

    @Serializable
    data object Attendance : ScreenRoute

    @Serializable
    data object Note : ScreenRoute

    @Serializable
    data object Receipt : ScreenRoute

    @Serializable
    data object Layer : ScreenRoute

    @Serializable
    data object Onboarding : ScreenRoute
}
