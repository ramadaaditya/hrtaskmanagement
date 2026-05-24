package com.ramstudio.hrtaskmanagement.feature.onboarding.presentation.onboarding

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices.PIXEL_4
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.ramstudio.hrtaskmanagement.core.designsystem.component.MeetingCard
import com.ramstudio.hrtaskmanagement.core.designsystem.component.TaskCard
import com.ramstudio.hrtaskmanagement.core.designsystem.component.WorkingLevelCard
import com.ramstudio.hrtaskmanagement.core.designsystem.component.WorkingPeriodCards
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme
import kotlinx.coroutines.launch

@Composable
fun OnBoarding(
    modifier: Modifier = Modifier,
    onSignInClick: () -> Unit = {},
    onSignUpClick: () -> Unit = {}
) {
    val pages = remember {
        listOf(
            OnboardingPageUi(
                title = "Welcome to Workmate!",
                description = "Make smart decisions, set clear timelines, and track every task in one place.",
                visualContent = {
                    StackedTaskMeetingPreview()
                }
            ),
            OnboardingPageUi(
                title = "Manage Stress Effectively",
                description = "Stay Balanced! Track your workload and maintain a healthy stress level with ease.",
                visualContent = {
                    StackedWorkingLevelPreview()
                }
            ),
            OnboardingPageUi(
                title = "Plan for Success",
                description = "Your Journey Starts Here! Earn achievement badges as you conquer your tasks. Let’s get started!",
                visualContent = {
                    StackedTaskMeetingPreview()
                }
            ),
            OnboardingPageUi(
                title = "Navigate Your Work \n Journey Efficient & Easy",
                description = "Increase your work management & career development radically",
                visualContent = {
                    StackedTaskMeetingPreview()
                }
            )
        )
    }
    val pagerState = rememberPagerState(pageCount = { pages.size })
    SetStatusBarColor(
        color = MaterialTheme.colorScheme.primary,
        darkIcons = false
    )
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        0.0f to MaterialTheme.colorScheme.primary,
                        0.5f to MaterialTheme.colorScheme.background,
                        1.0f to MaterialTheme.colorScheme.background
                    )
                )
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { pageIndex ->
                OnboardingPageContent(
                    page = pages[pageIndex],
                )
            }
            BottomSection(
                pagerState = pagerState,
                pageCount = pages.size,
                onSignInClick = onSignInClick,
                onSignUpClick = onSignUpClick
            )

        }
    }
}

@Composable
fun BottomSection(
    pagerState: PagerState,
    pageCount: Int,
    onSignInClick: () -> Unit,
    onSignUpClick: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    val isLastPage = pagerState.currentPage == pageCount - 1

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        DotsIndicator(
            totalDots = pageCount,
            selectedIndex = pagerState.currentPage
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (isLastPage) {
                    onSignInClick()
                } else {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(
                            pagerState.currentPage + 1
                        )
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(50)
        ) {
            Text(if (isLastPage) "Sign In" else "Next")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                if (isLastPage) {
                    onSignUpClick()
                } else {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(pageCount - 1)
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(50)
        ) {
            Text(if (isLastPage) "Sign Up" else "Skip")
        }
    }
}

@Composable
private fun OnboardingPageContent(
    page: OnboardingPageUi,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            page.visualContent(this)
        }
        Spacer(Modifier.height(80.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = page.title,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = page.description,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                )
            }

        }
    }
}

@Composable
private fun StackedTaskMeetingPreview(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .scale(0.8f)
                .graphicsLayer {
                    rotationZ = -7f
                }
        ) {
            MeetingCard()
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .offset(x = 30.dp, y = 70.dp)
                .scale(0.8f)
                .graphicsLayer {
                    rotationZ = -7f
                }
        ) {
            TaskCard()
        }
    }
}

@Composable
private fun StackedWorkingLevelPreview(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .scale(0.8f)
                .graphicsLayer {
                    rotationZ = -7f
                }
        ) {
            WorkingLevelCard()
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .offset(x = 30.dp, y = 70.dp)
                .scale(0.8f)
                .graphicsLayer {
                    rotationZ = -7f
                }
        ) {
            WorkingPeriodCards()
        }
    }
}


@Composable
private fun DotsIndicator(totalDots: Int, selectedIndex: Int) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        repeat(totalDots) { index ->
            Box(
                modifier = Modifier
                    .height(8.dp)
                    .width(if (index == selectedIndex) 24.dp else 8.dp)
                    .clip(RoundedCornerShape(50))
                    .background(
                        if (index == selectedIndex) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                        }
                    )
            )
        }
    }
}

private data class OnboardingPageUi(
    val title: String,
    val description: String,
    val visualContent: @Composable BoxScope.() -> Unit
)

@Composable
fun SetStatusBarColor(
    color: Color,
    darkIcons: Boolean
) {
    val view = LocalView.current

    SideEffect {
        val window = (view.context as Activity).window
        window.statusBarColor = color.toArgb()

        WindowCompat.getInsetsController(window, view).apply {
            isAppearanceLightStatusBars = darkIcons
        }
    }
}

@Preview(showBackground = true, device = PIXEL_4)
@Composable
private fun OnBoardingPreview() {
    HRTaskManagementTheme {
        OnBoarding()
    }
}
