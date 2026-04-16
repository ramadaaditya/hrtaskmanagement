package com.ramstudio.hrtaskmanagement.ui.presentation.onboarding

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.captionBarPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices.PIXEL_4
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ramstudio.hrtaskmanagement.ui.component.MeetingCard
import com.ramstudio.hrtaskmanagement.ui.component.TaskCard
import com.ramstudio.hrtaskmanagement.ui.theme.HRTaskManagementTheme

@Composable
fun OnBoarding(modifier: Modifier = Modifier) {

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    brush = Brush.verticalGradient(
                        0.0f to MaterialTheme.colorScheme.primary,
                        0.5f to MaterialTheme.colorScheme.background,
                        1.0f to MaterialTheme.colorScheme.background
                    )
                ),
        ) {
            Spacer(modifier = Modifier.height(30.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
                    .height(320.dp)
                    .padding(horizontal = 16.dp)
            ) {
                MeetingCard(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .scale(0.80f)
                        .graphicsLayer {
                            rotationZ = -6f
                            shadowElevation = 8.dp.toPx()
                        }
                        .shadow(elevation = 8.dp, shape = RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.background)
                )

                TaskCard(
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .align(Alignment.TopStart)
                        .scale(0.80f)
                        .offset(x = 40.dp, y = 100.dp)
                        .graphicsLayer {
                            rotationZ = -6f
                            shadowElevation = 16.dp.toPx()
                        }
                        .shadow(elevation = 16.dp, shape = RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.background)
                )
            }

            Spacer(modifier = Modifier.height(80.dp))
            // ✅ Bottom Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Welcome to Workmate!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Make Smart Decisions! Set clear timelines for projects and celebrate your achievements!",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // ✅ Dot Indicator
                DotsIndicator(totalDots = 3, selectedIndex = 0)

                Spacer(modifier = Modifier.height(24.dp))

                // ✅ Next Button
                Button(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("Next", style = MaterialTheme.typography.labelLarge)
                }

                Spacer(modifier = Modifier.height(12.dp))

                // ✅ Skip Button (outlined)
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
                ) {
                    Text(
                        "Skip",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}


@Composable
fun DotsIndicator(totalDots: Int, selectedIndex: Int) {
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        repeat(totalDots) { index ->
            Box(
                modifier = Modifier
                    .height(8.dp)
                    .width(if (index == selectedIndex) 24.dp else 8.dp) // Dot aktif lebih panjang
                    .clip(RoundedCornerShape(50))
                    .background(
                        if (index == selectedIndex)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                    )
            )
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