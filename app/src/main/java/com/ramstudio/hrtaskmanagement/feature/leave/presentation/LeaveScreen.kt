package com.ramstudio.hrtaskmanagement.feature.leave.presentation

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ramstudio.hrtaskmanagement.core.designsystem.HrTaskIcons
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PageBackground
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PurpleGradientStart
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.SurfaceSubtle
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextPrimary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextSecondary

data class LeaveUiState(
    val availableLeave: String = "20",
    val usedLeave: String = "2",
    val leaveHistory: List<LeaveHistory> = listOf(
        LeaveHistory(
            submitDate = "18 September 2024",
            leaveDate = "20 Sept - 22 Sept",
            totalDays = "2 Days",
            statusText = "Approved at 19 Sept 2024",
            approvedBy = "Elaine"
        )
    )
)

data class LeaveHistory(
    val submitDate: String,
    val leaveDate: String,
    val totalDays: String,
    val statusText: String,
    val approvedBy: String
)
// ---------------------------

@Composable
fun LeaveSummaryScreenRoute(
    modifier: Modifier = Modifier,
    // viewModel: LeaveViewModel = hiltViewModel()
) {
    // val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Menggunakan dummy state untuk preview
    val uiState = LeaveUiState()

    LeaveSummaryContent(
        uiState = uiState,
        onSubmitLeave = { /* viewModel.onSubmitLeave() */ },
        modifier = modifier
    )
}

@Composable
fun LeaveSummaryContent(
    uiState: LeaveUiState,
    onSubmitLeave: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PageBackground)
    ) {
        // 1. Header Gradient Background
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
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    Text(
                        text = "Leave Summary",
                        style = HRTaskManagementTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Submit Leave",
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                        style = HRTaskManagementTheme.typography.labelLarge
                    )
                }

                Image(
                    painter = painterResource(HrTaskIcons.leaveImage),
                    contentDescription = null,
                    modifier = Modifier.size(100.dp)
                )
            }
        }

        // 2. Scrollable Content
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            // Bottom padding ditambahkan agar tidak tertutup button submit di bawah
            contentPadding = PaddingValues(top = 140.dp, bottom = 100.dp)
        ) {
            item {
                TotalLeaveCard(
                    uiState = uiState,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                LeaveTabs(modifier = Modifier.padding(horizontal = 24.dp))
                Spacer(modifier = Modifier.height(16.dp))
            }

            items(uiState.leaveHistory) { history ->
                LeaveHistoryCard(
                    history = history,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                )
            }
        }

        // 3. Floating Bottom Button
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {
            Button(
                onClick = onSubmitLeave,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(24.dp)
            ) {
                Text(text = "Submit Leave", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun TotalLeaveCard(
    uiState: LeaveUiState,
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
                text = "Total Leave",
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = TextPrimary
            )
            Text(
                text = "Period 1 Jan 2024 - 30 Dec 2024",
                fontSize = 10.sp,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                LeaveInfoBox(
                    title = "Available",
                    value = uiState.availableLeave,
                    dotColor = Color(0xFF00C853), // Hijau
                    modifier = Modifier.weight(1f)
                )
                LeaveInfoBox(
                    title = "Leave Used",
                    value = uiState.usedLeave,
                    dotColor = MaterialTheme.colorScheme.primary, // Ungu
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun LeaveInfoBox(
    title: String,
    value: String,
    dotColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(SurfaceSubtle) // Sama seperti TimeBox di referensi
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(dotColor, CircleShape)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = title, fontSize = 10.sp, color = TextSecondary)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = value, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
    }
}

@Composable
fun LeaveTabs(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surface),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Review",
            fontSize = 12.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 12.dp)
        )

        // Tab Aktif (Approved)
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.primary)
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Approved",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Medium
            )
        }

        Text(
            text = "Rejected",
            fontSize = 12.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 12.dp)
        )
    }
}

@Composable
fun LeaveHistoryCard(history: LeaveHistory, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(vertical = 16.dp, horizontal = 16.dp)
    ) {
        // Tanggal Pengajuan
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(HrTaskIcons.unSelectedCalendar), // Sesuaikan icon kalender
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = history.submitDate,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
            )
        }

        // Box Detail Leave
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceSubtle)
                .border(
                    1.dp,
                    HRTaskManagementTheme.colorScheme.outline.copy(alpha = 0.5f),
                    RoundedCornerShape(12.dp)
                )
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = "Leave Date", fontSize = 10.sp, color = TextSecondary)
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = history.leaveDate,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(text = "Total Leave", fontSize = 10.sp, color = TextSecondary)
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = history.totalDays,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Status Footer
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(HrTaskIcons.checklist), // Sesuaikan dengan icon centang hijau
                    contentDescription = null,
                    tint = Color(0xFF00C853), // Warna hijau
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = history.statusText,
                    fontSize = 10.sp,
                    color = Color(0xFF00C853),
                    fontWeight = FontWeight.Medium
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "By", fontSize = 10.sp, color = TextSecondary)
                Spacer(modifier = Modifier.width(4.dp))
                // Ganti dengan Image Avatar yang sesuai
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .background(Color.LightGray, CircleShape)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = history.approvedBy,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LeaveSummaryScreenPreview() {
    MaterialTheme {
        LeaveSummaryContent(
            uiState = LeaveUiState(),
            onSubmitLeave = {}
        )
    }
}