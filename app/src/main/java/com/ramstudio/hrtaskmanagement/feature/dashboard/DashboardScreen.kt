package com.ramstudio.hrtaskmanagement.feature.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ramstudio.hrtaskmanagement.core.designsystem.component.MeetingCard
import com.ramstudio.hrtaskmanagement.core.designsystem.component.TaskCard
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AvatarPink
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.OverlayWhite20
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Purple500

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    // Observasi state secara aman mengikuti lifecycle
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Evaluasi state LCE yang aktif saat ini
    when (val state = uiState) {
        is DashboardUiState.Loading -> {
            // Tampilan saat proses memuat data
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Purple500)
            }
        }

        is DashboardUiState.Error -> {
            // Tampilan saat terjadi kesalahan (Error)
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                // Asumsi state.message menyimpan pesan error
                Text(
                    text = state.message ?: "Terjadi Kesalahan",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        is DashboardUiState.Success -> {
            // Tampilan saat data berhasil dimuat
            HomeContent(
                modifier = modifier,
                userData = state.data // Pastikan state.data ada di dalam data class Success Anda
            )
        }
    }
}

// Ubah parameter dari DashboardUiState menjadi UserProfileData langsung
@Composable
fun HomeContent(modifier: Modifier = Modifier, userData: UserProfileData) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp), // Padding standar desain material
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(24.dp))
            // Passing data langsung ke header
            HomeHeader(uiState = userData)
        }
        item {
            WorkSummaryBanner()
        }

        // AREA KONTEN ANDA
        item {
            MeetingCard()
        }
        item {
            TaskCard()
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

@Composable
fun HomeHeader(uiState: UserProfileData) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Avatar Placeholder
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(AvatarPink),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, contentDescription = "Avatar", tint = MaterialTheme.colorScheme.onPrimary)
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Name & Role
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = uiState.name,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onBackground
                )
                if (uiState.isVerified) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Verified",
                        tint = Purple500,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Text(
                text = uiState.role,
                style = MaterialTheme.typography.labelMedium,
                color = Purple500
            )
        }

        // Action Buttons
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            HeaderIconButton(icon = Icons.Default.Notifications)
            HeaderIconButton(icon = Icons.Default.Notifications)
        }
    }
}

@Composable
fun HeaderIconButton(
    icon: ImageVector,
    onClick: () -> Unit = {}
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant) // Menggunakan Purple50
    ) {
        Icon(
            imageVector = icon, // Ganti dengan painterResource untuk custom icon
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
fun WorkSummaryBanner() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Purple500)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .align(Alignment.CenterStart)
            ) {
                Text(
                    text = "My Work Summary",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Today task & presence activity",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                )
            }

            // Ganti ini dengan Image vector/png kamera pengawas Anda
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .align(Alignment.BottomEnd)
                    .padding(end = 8.dp, bottom = 8.dp)
                    .background(OverlayWhite20, CircleShape)
            )
        }
    }
}
