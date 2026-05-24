package com.ramstudio.hrtaskmanagement.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme
import com.ramstudio.hrtaskmanagement.core.navigation.ScreenRoute
import com.ramstudio.hrtaskmanagement.core.navigation.TOP_LEVEL_NAV_ITEMS
import com.ramstudio.hrtaskmanagement.core.navigation.rememberNavigationState
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HRTaskManagementTheme {
                val navState = rememberNavigationState(
                    startRoute = ScreenRoute.Onboarding,
                    topLevelRoutes = TOP_LEVEL_NAV_ITEMS.keys + ScreenRoute.Onboarding
                )
                HrApp(navState)
            }
        }
    }
}