package com.ramstudio.hrtaskmanagement.core.designsystem.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.PIXEL_5
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ramstudio.hrtaskmanagement.R
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AccentContainer
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AvatarBlue
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AvatarPeach
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AvatarRose
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.BorderLight
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextPrimary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextSecondary

@Composable
fun MeetingCard(modifier: Modifier = Modifier) {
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
                text = "Today Meeting",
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
                    text = "2",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }

        Text(
            text = "Your schedule for the day",
            color = TextSecondary,
            fontSize = 14.sp,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        // --- Daftar Pertemuan ---
        MeetingItem(
            title = "Townhall Meeting",
            time = "01:30 AM - 02:00 AM",
            additionalCount = 3
        )

        Spacer(modifier = Modifier.height(12.dp))

        MeetingItem(
            title = "Dashboard Report",
            time = "01:30 AM - 02:00 AM"
        )
    }
}

@Composable
fun MeetingItem(
    modifier: Modifier = Modifier,
    title: String,
    time: String,
    additionalCount: Int? = null,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Baris Atas: Icon Video, Judul, Icon Jam, dan Waktu
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Icon Bulat Ungu
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_video),
                        contentDescription = "Video",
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

                // Pendorong ruang kosong agar jam rata kanan
                Spacer(modifier = Modifier.weight(1f))

                Icon(
                    painter = painterResource(id = R.drawable.ic_clock),
                    contentDescription = "Clock",
                    tint = TextSecondary,
                    modifier = Modifier.size(16.dp)
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = time,
                    color = TextSecondary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Baris Bawah: Avatar, Extra Count (+3), dan Tombol Join
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Efek Overlapping Avatar menggunakan negative spacing
                Row(
                    horizontalArrangement = Arrangement.spacedBy((-10).dp)
                ) {
                    AvatarPlaceholderMock(AvatarPeach)
                    AvatarPlaceholderMock(AvatarRose)
                    AvatarPlaceholderMock(AvatarBlue)
                }

                if (additionalCount != null) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "+$additionalCount",
                        fontSize = 14.sp,
                        color = TextPrimary,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Pendorong agar tombol rata kanan
                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = { /* TODO */ },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(50), // Oval penuh
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Text(text = "Join Meet", fontSize = 14.sp)
                }
            }
        }
    }
}

// Komponen bantuan untuk membuat placeholder avatar (Mockup visual)
@Composable
private fun AvatarPlaceholderMock(color: Color) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape)
            .background(color, CircleShape)
    )
}

@Preview(showBackground = true, device = PIXEL_5)
@Composable
private fun MeetingCardPreview() {
    HRTaskManagementTheme {
        MeetingCard()
    }
}
