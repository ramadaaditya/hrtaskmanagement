package com.ramstudio.hrtaskmanagement.core.designsystem.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ramstudio.hrtaskmanagement.R
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AccentContainer
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.BorderSubtle
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.ChipBackgroundMuted
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.ChipContentMuted
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Error400
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Gray400
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Gray200
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextPrimary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextSecondary
@Composable
fun TaskCard(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(16.dp))
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)

    ) {
        // --- Bagian Header ---
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Today Task",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .background(AccentContainer, RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "1",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }

        Text(
            text = "The tasks assigned to you for today",
            color = TextSecondary,
            fontSize = 14.sp,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        // --- Item Task ---
        TaskItem(
            title = "Wiring Dashboard Analytics",
            status = "In Progress",
            priority = "High",
            progress = 0.85f, // 85%
            date = "27 April",
            comments = 2
        )
    }
}

@Composable
fun TaskItem(
    title: String,
    status: String,
    priority: String,
    progress: Float,
    date: String,
    comments: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderSubtle),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_thunder),
                        contentDescription = "Task Icon",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 2. Baris Tag (Status & Priority)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Status Tag (In Progress)
                TagChip(
                    text = status,
                    iconRes = R.drawable.ic_clock, // Icon jam kecil
                    backgroundColor = ChipBackgroundMuted,
                    contentColor = ChipContentMuted
                )

                // Priority Tag (High)
                TagChip(
                    text = priority,
                    iconRes = R.drawable.ic_flag, // Icon bendera kecil
                    backgroundColor = Error400,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 3. Progress Bar
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(50)), // Membulatkan background/track
                color = MaterialTheme.colorScheme.primary,
                trackColor = Gray200,
                strokeCap = StrokeCap.Round // Membulatkan ujung bar progress
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 4. Baris Bawah: Avatars, Date, dan Comment
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Avatars (Overlapping)
                Row(
                    horizontalArrangement = Arrangement.spacedBy((-10).dp)
                ) {
                    AvatarPlaceholderMock(R.drawable.profile1)
                    AvatarPlaceholderMock(R.drawable.profile2)
                    AvatarPlaceholderMock(R.drawable.profile3)
                }

                Spacer(modifier = Modifier.weight(1f))

                // Date Badge
                InfoBadge(iconRes = R.drawable.ic_calender, text = date)

                Spacer(modifier = Modifier.width(8.dp))

                // Comments Badge
                InfoBadge(iconRes = R.drawable.ic_chat, text = comments.toString())
            }
        }
    }
}

// Komponen bantuan untuk membuat Tag (Status/Priority)
@Composable
fun TagChip(text: String, iconRes: Int, backgroundColor: Color, contentColor: Color) {
    Row(
        modifier = Modifier
            .background(backgroundColor, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = text,
            color = contentColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

// Komponen bantuan untuk Info (Date/Comment) di bagian bawah
@Composable
fun InfoBadge(iconRes: Int, text: String) {
    Row(
        modifier = Modifier
            .border(1.dp, BorderSubtle, RoundedCornerShape(50))
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = Gray400,
            modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = text,
            color = TextPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

// Placeholder Avatar dari desain sebelumnya
@Composable
private fun AvatarPlaceholderMock(avatarRes: Int) {
    Image(
        painter = painterResource(id = avatarRes),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(32.dp)
            .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape)
            .clip(CircleShape)
    )
}

@Preview(showBackground = true)
@Composable
private fun TaskCardPreview() {
    HRTaskManagementTheme {
        TaskCard()
    }
}
