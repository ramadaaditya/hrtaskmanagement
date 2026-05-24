package com.ramstudio.hrtaskmanagement.feature.attendance.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ramstudio.hrtaskmanagement.core.designsystem.HrTaskIcons
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PageBackground
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PurpleGradientStart
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.SurfaceSubtle
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextPrimary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextSecondary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme


@Composable
fun ClockInScreenRoute(
    modifier: Modifier = Modifier,
    viewModel: AttendanceViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ClockInContent(
        uiState = uiState,
        onClockInSubmit = { /* viewModel.onClockIn() */ },
        modifier = modifier
    )
}

@Composable
fun ClockInContent(
    uiState: ClockInUiState,
    onClockInSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PageBackground)
    ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(PurpleGradientStart, MaterialTheme.colorScheme.primary)
                        ),
                        shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                    ),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 24.dp, end = 24.dp, top = 40.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Let's Clock-In!",
                            style = HRTaskManagementTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Don't miss your clock in schedule",
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                            style = HRTaskManagementTheme.typography.labelLarge
                        )
                    }

                    Image(painter = painterResource(HrTaskIcons.clockInImage), contentDescription = null)
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 140.dp, bottom = 24.dp)
            ) {
                item {
                    SummaryCard(
                        uiState = uiState,
                        onClockInSubmit = onClockInSubmit,
                        modifier = Modifier.padding(horizontal = 24.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }

                items(uiState.historyList) { history ->
                    HistoryItemCard(
                        history = history,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                    )
                }
            }
        }
}


@Composable
fun SummaryCard(
    uiState: ClockInUiState,
    onClockInSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Total Working Hour",
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = TextPrimary
            )
            Text(
                text = "Paid Period 1 Sept 2024 - 30 Sept 2024",
                fontSize = 10.sp,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TimeBox(
                    title = "Today",
                    time = uiState.todayHours,
                    modifier = Modifier.weight(1f)
                )
                TimeBox(
                    title = "This Pay Period",
                    time = uiState.thisPeriodHours,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onClockInSubmit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(24.dp),
                enabled = !uiState.isLoading
            ) {
                Text(text = "Clock In", fontSize = 16.sp, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
fun TimeBox(title: String, time: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(SurfaceSubtle)
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(HrTaskIcons.clock),
                contentDescription = null,
                modifier = Modifier.size(12.dp),
                tint = TextSecondary
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = title, fontSize = 10.sp, color = TextSecondary)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = time, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
    }
}

@Composable
fun HistoryItemCard(history: AttendanceHistory, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(HRTaskManagementTheme.colorScheme.background)
            .padding(vertical = 12.dp, horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(HrTaskIcons.unSelectedCalendar),
                contentDescription = null,
                tint = HRTaskManagementTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = history.date,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(1.dp, HRTaskManagementTheme.colorScheme.outline, RoundedCornerShape(12.dp))
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = "Total Hours", fontSize = 10.sp, color = TextSecondary)
                Text(
                    text = history.totalHours,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
            }
            Column {
                Text(text = "Clock In & Out", fontSize = 10.sp, color = TextSecondary)
                Text(
                    text = history.clockInOutTime,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ClockInScreenPreview() {
    MaterialTheme {
        ClockInContent(
            uiState = ClockInUiState(),
            onClockInSubmit = {}
        )
    }
}
