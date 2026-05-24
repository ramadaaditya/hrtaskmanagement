package com.ramstudio.hrtaskmanagement.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextPrimary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextSecondary

/**
 * Reusable component untuk menampilkan Empty State di dalam Card.
 *
 * @param headerTitle Judul di pojok kiri atas (contoh: "Expense").
 * @param headerSubtitle Subjudul di bawah headerTitle (contoh: "Expense Rejected").
 * @param iconPainter Gambar ilustrasi utama di tengah.
 * @param title Judul utama Empty State (contoh: "No Expense Rejected").
 * @param description Teks penjelasan detail di bawah judul utama.
 * @param modifier Modifier tambahan jika diperlukan.
 */
@Composable
fun EmptyStateCard(
    headerTitle: String,
    headerSubtitle: String,
    iconPainter: Painter,
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = HRTaskManagementTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            // --- HEADER SECTION ---
            Text(
                text = headerTitle,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = headerSubtitle,
                fontSize = 14.sp,
                color = TextSecondary
            )

            // Spacing yang cukup lebar antara header dan content tengah
            Spacer(modifier = Modifier.height(64.dp))

            // --- CENTER CONTENT SECTION ---
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Ilustrasi
                Image(
                    painter = iconPainter,
                    contentDescription = "Empty State Illustration",
                    modifier = Modifier.size(100.dp) // Sesuaikan ukuran gambar dengan kebutuhan
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Judul Empty State
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = TextPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Deskripsi Empty State
                Text(
                    text = description,
                    fontSize = 12.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    lineHeight = 18.sp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Spacing di bagian bawah agar tidak terlalu mepet
            Spacer(modifier = Modifier.height(64.dp))
        }
    }
}
