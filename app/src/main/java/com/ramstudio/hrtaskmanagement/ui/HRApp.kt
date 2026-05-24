package com.ramstudio.hrtaskmanagement.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.BlackBackground
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Gray500
import com.ramstudio.hrtaskmanagement.core.navigation.NavigationState
import com.ramstudio.hrtaskmanagement.core.navigation.Navigator
import com.ramstudio.hrtaskmanagement.core.navigation.ScreenRoute
import com.ramstudio.hrtaskmanagement.core.navigation.TOP_LEVEL_NAV_ITEMS
import com.ramstudio.hrtaskmanagement.feature.attendance.presentation.ClockInScreenRoute
import com.ramstudio.hrtaskmanagement.feature.auth.SignInScreen
import com.ramstudio.hrtaskmanagement.feature.auth.SignUpScreenRoute
import com.ramstudio.hrtaskmanagement.feature.dashboard.DashboardScreen
import com.ramstudio.hrtaskmanagement.feature.expense.ExpenseScreenRoute
import com.ramstudio.hrtaskmanagement.feature.onboarding.presentation.onboarding.OnBoarding
import com.ramstudio.hrtaskmanagement.feature.task.presentation.TaskScreenRoute

@Composable
fun HrApp(
    navState: NavigationState
) {
    val navigator = remember(navState) { Navigator(navState) }
    val currentTopLevelDestination = navState.topLevelRoute
    val currentActiveStack = navState.backStacks[currentTopLevelDestination]
    val currentActiveRoute = currentActiveStack?.lastOrNull() ?: currentTopLevelDestination

    val hideNavigationSuite = currentActiveRoute is ScreenRoute.Onboarding ||
            currentActiveRoute is ScreenRoute.SignInNavKey ||
            currentActiveRoute is ScreenRoute.SignUp ||
            currentActiveStack?.size?.let { it > 1 } ?: false

    if (hideNavigationSuite) {
        Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->
            HRNavDisplay(
                navigator = navigator,
                currentActiveStack = currentActiveStack?.toList() ?: listOf(currentTopLevelDestination),
                modifier = Modifier.padding(paddingValues)
            )
        }
    } else {
        NavigationSuiteScaffold(
            navigationSuiteItems = {
                TOP_LEVEL_NAV_ITEMS.forEach { (navKey, navItem) ->
                    item(
                        selected = navKey == currentTopLevelDestination,
                        onClick = {
                            navigator.navigate(navKey)
                        },
                        label = { Text(text = stringResource(navItem.titleTextId)) },
                        icon = {
                            val iconResId = if (navItem == currentTopLevelDestination) {
                                navItem.selectedIcon
                            } else {
                                navItem.unselectedIcon
                            }

                            Icon(
                                painter = painterResource(id = iconResId),
                                contentDescription = stringResource(navItem.titleTextId)
                            )
                        },
                    )
                }
            }
        ) { Scaffold(
                modifier =  Modifier.fillMaxSize()
            ) { paddingValues ->
                HRNavDisplay(
                    navigator = navigator,
                    currentActiveStack = currentActiveStack ?: emptyList(),
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }
}


@Composable
private fun BottomTabPlaceholder(title: String) {
    Text(
        text = title,
        modifier = Modifier.padding(24.dp),
        style = MaterialTheme.typography.headlineSmall
    )
}


@Composable
private fun HRNavDisplay(
    navigator: Navigator,
    currentActiveStack : List<Any>,
    modifier: Modifier = Modifier
) {
    NavDisplay(
        modifier = modifier
            .fillMaxSize(),
        backStack = currentActiveStack,
        entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator()),
        onBack = {
            navigator.goBack()
        },
        entryProvider = entryProvider {
            entry<ScreenRoute.Onboarding> {
                OnBoarding(
                    onSignInClick = { navigator.navigate(ScreenRoute.SignInNavKey) },
                    onSignUpClick = { navigator.navigate(ScreenRoute.SignUp) }
                )
            }
            entry<ScreenRoute.SignInNavKey> {
                SignInScreen(
                    onBack = {
                       navigator.goBack()
                    },
                    onLoginSuccess = {
                        navigator.navigate(ScreenRoute.Dashboard)
                    },
                    onSignUpClick = {
                        navigator.navigate(ScreenRoute.SignUp)
                    }
                )
            }
            entry<ScreenRoute.SignUp> {
                SignUpScreenRoute(
                    onNavigateToLogin = {
                        navigator.navigate(ScreenRoute.SignInNavKey)
                    }
                )
            }
            entry<ScreenRoute.Dashboard> {
                DashboardScreen()
            }
            entry<ScreenRoute.Attendance> {
                ClockInScreenRoute()
            }
            entry<ScreenRoute.Note> {
                TaskScreenRoute()
            }
            entry<ScreenRoute.Receipt> {
                ExpenseScreenRoute()
            }
            entry<ScreenRoute.Layer> {
                BottomTabPlaceholder(title = "Layers")
            }
        }
    )
}