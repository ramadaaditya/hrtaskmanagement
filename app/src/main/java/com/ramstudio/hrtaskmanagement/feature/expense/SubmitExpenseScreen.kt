package com.ramstudio.hrtaskmanagement.feature.expense

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AccentContainer
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AccentContainerLight
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.BorderSubtle
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PageBackground
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextPrimary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextSecondary

@Composable
fun SubmitExpenseScreen() {
    Scaffold(
        containerColor = PageBackground,
        topBar = { TopBar() },
        bottomBar = { SubmitButton() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            BannerSection()
            Spacer(modifier = Modifier.height(16.dp))
            FormSection()
        }
    }
}

@Composable
fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .statusBarsPadding(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Tombol Back
        IconButton(
            onClick = { /* TODO: Handle Back */ },
            modifier = Modifier
                .size(40.dp)
                .background(AccentContainer, CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.primary
            )
        }

        // Judul (Di-centerkan menggunakan weight)
        Text(
            text = "Submit Expense",
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = TextPrimary
        )

        // Placeholder kosong agar judul benar-benar di tengah
        Spacer(modifier = Modifier.size(40.dp))
    }
}

@Composable
fun BannerSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(140.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.primary)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Ensure All Document Well Prepared",
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "1000+ Expenses already approved",
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                fontSize = 12.sp
            )
        }

        // Gambar Avatar di bawah tengah
        // Ganti R.drawable.avatars dengan nama file drawable Anda
        /*
        Image(
            painter = painterResource(id = R.drawable.avatars),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .height(60.dp)
        )
        */
    }
}

@Composable
fun FormSection() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Text(
                text = "Fill Claim Information",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Information about claim details",
                fontSize = 12.sp,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(24.dp))
            UploadDocumentArea()

            Spacer(modifier = Modifier.height(24.dp))
            CustomInputField(
                label = "Expense Category",
                placeholder = "Select Category",
                leadingIcon = Icons.Default.Category,
                trailingIcon = Icons.Default.KeyboardArrowDown
            )

            Spacer(modifier = Modifier.height(16.dp))
            CustomInputField(
                label = "Transaction Date",
                placeholder = "Enter Transaction Date",
                leadingIcon = Icons.Default.DateRange,
                trailingIcon = Icons.Default.KeyboardArrowDown
            )

            Spacer(modifier = Modifier.height(16.dp))
            CustomInputField(
                label = "Expense Amount (\$USD)",
                placeholder = "Enter Amount",
                leadingIcon = Icons.Default.AttachMoney,
                trailingIcon = null
            )

            Spacer(modifier = Modifier.height(16.dp))
            CustomInputField(
                label = "Expense Description",
                placeholder = "Enter Expense Description",
                leadingIcon = null,
                trailingIcon = null,
                isMultiline = true
            )
        }
    }
}

@Composable
fun UploadDocumentArea() {
    val stroke = Stroke(
        width = 4f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(20f, 20f), 0f)
    )
    val dashColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(AccentContainerLight, RoundedCornerShape(12.dp))
            .drawBehind {
                drawRoundRect(
                    color = dashColor,
                    style = stroke,
                    cornerRadius = CornerRadius(12.dp.toPx())
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(AccentContainer, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.CloudUpload,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Upload Claim Document",
                color = MaterialTheme.colorScheme.primary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Format should be in .pdf .jpeg .png less than 5MB",
                color = TextSecondary,
                fontSize = 10.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomInputField(
    label: String,
    placeholder: String,
    leadingIcon: ImageVector?,
    trailingIcon: ImageVector?,
    isMultiline: Boolean = false
) {
    Column {
        Text(
            text = label,
            fontSize = 12.sp,
            color = TextSecondary,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = "",
            onValueChange = { },
            placeholder = {
                Text(text = placeholder, color = TextSecondary, fontSize = 14.sp)
            },
            leadingIcon = if (leadingIcon != null) {
                { Icon(imageVector = leadingIcon, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
            } else null,
            trailingIcon = if (trailingIcon != null) {
                { Icon(imageVector = trailingIcon, contentDescription = null, tint = TextSecondary) }
            } else null,
            modifier = Modifier
                .fillMaxWidth()
                .height(if (isMultiline) 120.dp else 56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = BorderSubtle,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = Color.Transparent
            ),
            singleLine = !isMultiline,
            maxLines = if (isMultiline) 5 else 1
        )
    }
}

@Composable
fun SubmitButton() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        Button(
            onClick = { /* TODO: Handle Submit */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text(
                text = "Submit Expense",
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}

@Preview
@Composable
private fun SubmitExpenseScreenPreview() {
    HRTaskManagementTheme {
        SubmitExpenseScreen()
    }
}
