package com.ramstudio.hrtaskmanagement.feature.leave.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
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
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PurpleGradientStart
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextPrimary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmitLeaveBottomSheet(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    sheetState: SheetState = rememberModalBottomSheetState()
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
        dragHandle = null // Menghilangkan garis handle standar agar mirip desain
    ) {
        SubmitLeaveSheetContent(
            onConfirm = onConfirm,
            onDismiss = onDismiss
        )
    }
}

@Composable
fun SubmitLeaveSheetContent(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    // Gunakan Box untuk membuat icon melayang di atas content
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 32.dp) // Padding bawah agar tidak mepet layar
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp) // Ruang untuk icon yang menonjol
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // 1. Title
            Text(
                text = "Submit Leave",
                style = HRTaskManagementTheme.typography.headlineSmall,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 2. Description
            Text(
                text = "Double-check your leave details to ensure everything is correct. Do you want to proceed?",
                style = HRTaskManagementTheme.typography.bodyMedium,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp),
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // 3. Confirm Button (Gradient/Primary)
            Button(
                onClick = onConfirm,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(26.dp)
            ) {
                Text(
                    text = "Yes, Submit",
                    style = HRTaskManagementTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4. Dismiss Button (Outlined/Text)
            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(26.dp),
                border = null // Menghilangkan border default
            ) {
                Text(
                    text = "No, Let me check",
                    style = HRTaskManagementTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // 5. Floating Icon Header
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-30).dp) // Menggeser icon ke atas melewati batas sheet
                .size(80.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(PurpleGradientStart, MaterialTheme.colorScheme.primary)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(HrTaskIcons.leaveImage), // Gunakan icon stack/leave
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(40.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SubmitLeaveSheetPreview() {
    HRTaskManagementTheme {
        Surface(color = Color.Gray) { // Simulasi background saat sheet muncul
            SubmitLeaveSheetContent(
                onConfirm = {},
                onDismiss = {}
            )
        }
    }
}