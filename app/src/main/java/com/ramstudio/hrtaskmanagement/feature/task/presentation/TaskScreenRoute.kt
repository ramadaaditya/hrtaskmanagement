package com.ramstudio.hrtaskmanagement.feature.task.presentation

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
import androidx.compose.foundation.layout.offset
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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ramstudio.hrtaskmanagement.core.designsystem.HrTaskIcons
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AvatarBlue
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AvatarPeach
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AvatarRose
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.ChipBackground
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Error600
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.OverlayWhite20
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PageBackground
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PurpleGradientStart
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Success600
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextPrimary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextSecondary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Warning600

// --- STATE & MODEL ---

data class TaskItem(
    val id: String,
    val title: String,
    val status: String,
    val priority: String,
    val progress: Float,
    val date: String,
    val commentCount: Int
)

data class TaskSummary(val toDo: Int, val inProgress: Int, val done: Int)

data class TaskUiState(
    val summary: TaskSummary = TaskSummary(5, 2, 1),
    val burnoutStatus: String = "Poor",
    val completedMoreTasksCount: Int = 8,
    val burnoutProgress: Float = 0.6f,
    val selectedFilter: String = "In Progress",
    val filters: List<Pair<String, Int>> = listOf("All" to 2, "In Progress" to 2, "Finish" to 2),
    val tasks: List<TaskItem> = listOf(
        TaskItem("1", "Wiring Dashboard Analytics", "In Progress", "High", 0.5f, "27 April", 2),
        TaskItem(
            "2",
            "API Dashboard Analytics Integration",
            "In Progress",
            "High",
            0.4f,
            "27 April",
            2
        )
    )
)

// --- ROUTE & SCREEN COMPOSABLE ---

@Composable
fun TaskScreenRoute(
    // viewModel: TaskViewModel = hiltViewModel()
) {
    // val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val uiState = TaskUiState() // Mock data

    TaskContent(
        uiState = uiState,
        onCreateTaskClick = { /* Handle Create Task */ },
        onFilterSelected = { /* viewModel.setFilter(it) */ }
    )
}

@Composable
fun TaskContent(
    uiState: TaskUiState,
    onCreateTaskClick: () -> Unit,
    onFilterSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        containerColor = PageBackground,
        bottomBar = {
            // Fixed Bottom Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PageBackground)
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                Button(
                    onClick = onCreateTaskClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(25.dp)
                ) {
                    Text("Create Task", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // 1. Purple Header Background
            HeaderBackground()

            // 2. Scrollable Content
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 140.dp, bottom = 24.dp)
            ) {
                // Summary Card overlapping the header
                item {
                    SummaryCard(uiState.summary, Modifier.padding(horizontal = 24.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Burnout Stats Card
                item {
                    BurnoutStatsCard(uiState, Modifier.padding(horizontal = 24.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Filter Chips
                item {
                    FilterRow(
                        filters = uiState.filters,
                        selectedFilter = uiState.selectedFilter,
                        onFilterSelected = onFilterSelected,
                        modifier = Modifier.padding(horizontal = 24.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Task List
                items(uiState.tasks) { task ->
                    TaskItemCard(task = task, Modifier.padding(horizontal = 24.dp, vertical = 8.dp))
                }
            }
        }
    }
}

// --- REUSABLE COMPONENTS ---

@Composable
fun HeaderBackground() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(PurpleGradientStart, MaterialTheme.colorScheme.primary)
                )
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, top = 40.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Challanges Awaiting",
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Let's tackle your to do list",
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                    fontSize = 12.sp
                )
            }
            // Illustration Placeholder

            Image(painter = painterResource(HrTaskIcons.taskImage), contentDescription = null)
//            Box(
//                modifier = Modifier
//                    .size(50.dp)
//                    .background(OverlayWhite20, RoundedCornerShape(12.dp)),
//                contentAlignment = Alignment.Center
//            ) {
//                Icon(
//                    painter = painterResource(HrTaskIcons.taskImage),
//                    contentDescription = null,
//                )
//            }
        }
    }
}

@Composable
fun SummaryCard(summary: TaskSummary, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(top = 12.dp, bottom = 16.dp)
        ) {
            Text(
                "Summary of Your Work",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = TextPrimary
            )
            Text("Your current task progress", fontSize = 10.sp, color = TextSecondary)

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatusItemBox(
                    title = "To Do",
                    count = summary.toDo,
                    iconColor = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f),
                    icon = painterResource(HrTaskIcons.todo)
                )
                StatusItemBox(
                    title = "In Progress",
                    count = summary.inProgress,
                    iconColor = Warning600,
                    modifier = Modifier.weight(1f),
                    icon = painterResource(HrTaskIcons.clock)
                )
                StatusItemBox(
                    title = "Done",
                    count = summary.done,
                    iconColor = Success600,
                    modifier = Modifier.weight(1f),
                    icon = painterResource(HrTaskIcons.checklist)
                )
            }
        }
    }
}

@Composable
fun StatusItemBox(
    icon: Painter,
    title: String,
    count: Int,
    iconColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .border(1.dp, ChipBackground, RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .clip(CircleShape)
            ) {
                Icon(painter = icon, contentDescription = null, tint = iconColor)
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = title, fontSize = 10.sp, color = TextSecondary)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = count.toString(),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
    }
}

@Composable
fun BurnoutStatsCard(uiState: TaskUiState, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Sprint 20 - Burnout Stats",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .background(Warning600, RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        uiState.burnoutStatus,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontSize = 10.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "You've completed ${uiState.completedMoreTasksCount} more tasks than usual, maintain your task with your supervisor",
                fontSize = 11.sp,
                color = TextSecondary,
                lineHeight = 16.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(HrTaskIcons.emojiBad),
                    contentDescription = null,
                    tint = Color.Unspecified
                )
                Spacer(modifier = Modifier.width(12.dp))
                LinearProgressIndicator(
                    progress = { uiState.burnoutProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = Warning600,
                    trackColor = ChipBackground,
                )
            }
        }
    }
}

@Composable
fun FilterRow(
    filters: List<Pair<String, Int>>,
    selectedFilter: String,
    onFilterSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        filters.forEach { (filterName, count) ->
            val isSelected = filterName == selectedFilter
            val bgColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent
            val textColor = if (isSelected) MaterialTheme.colorScheme.onPrimary else TextSecondary
            val badgeBg = if (isSelected) OverlayWhite20 else ChipBackground

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(32.dp))
                    .background(bgColor)
                    .border(
                        if (!isSelected) 1.dp else 0.dp,
                        ChipBackground,
                        RoundedCornerShape(32.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    filterName,
                    color = textColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(badgeBg, CircleShape)
                        .padding(horizontal = 6.dp, vertical = 2.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(count.toString(), color = textColor, fontSize = 10.sp)
                }
            }
        }
    }
}

@Composable
fun TaskItemCard(task: TaskItem, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(HrTaskIcons.thunder),
                        contentDescription = "Video",
                        tint = MaterialTheme.colorScheme.onPrimary,
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    task.title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TaskBadge(
                    task.status,
                    ChipBackground,
                    TextPrimary,
                    icon = painterResource(HrTaskIcons.clock),
                    iconColor = TextSecondary
                )
                TaskBadge(
                    task.priority,
                    Error600,
                    MaterialTheme.colorScheme.onPrimary,
                    icon = painterResource(HrTaskIcons.flag),
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            LinearProgressIndicator(
                progress = { task.progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = ChipBackground,
            )

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Mock Avatars
                Row {
                    listOf(AvatarPeach, AvatarRose, AvatarBlue).forEachIndexed { index, color ->
                        Box(
                            modifier = Modifier
                                .offset(x = if (index > 0) (-8 * index).dp else 0.dp)
                                .size(24.dp)
                                .border(1.dp, MaterialTheme.colorScheme.surface, CircleShape)
                                .background(color.copy(alpha = 0.5f), CircleShape)
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(HrTaskIcons.unSelectedCalendar),
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(task.date, fontSize = 10.sp, color = TextSecondary)
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(
                        painter = painterResource(HrTaskIcons.chat),
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(task.commentCount.toString(), fontSize = 10.sp, color = TextSecondary)
                }
            }
        }
    }
}

//@Composable
//fun TaskStatus(text: String, bgColor: Color, textColor: Color) {
//    Box(
//        modifier = Modifier
//            .background(bgColor, RoundedCornerShape(32.dp))
//            .padding(horizontal = 8.dp, vertical = 4.dp)
//    ) {
//        Row(modifier = Modifier.fillMaxWidth()){
//         Icon(
//             painter=painterResource(HrTasksIcons.clock), contentDescription = null
//         )
//
//        Text(text, color = textColor, fontSize = 10.sp, fontWeight = FontWeight.Medium)
//        }
//    }
//}

@Composable
fun TaskBadge(
    text: String,
    bgColor: Color,
    textColor: Color,
    icon: Painter,
    iconColor: Color = MaterialTheme.colorScheme.onPrimary
) {
    Row(
        modifier = Modifier
            .height(24.dp)
            .background(bgColor, RoundedCornerShape(32.dp))
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(10.dp),
            tint = iconColor
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(text, color = textColor, fontSize = 10.sp, fontWeight = FontWeight.Medium)
    }
}

@Preview(showBackground = true)
@Composable
fun TaskScreenPreview() {
    MaterialTheme { TaskScreenRoute() }
}
