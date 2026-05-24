package com.ramstudio.hrtaskmanagement.feature.task.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ramstudio.hrtaskmanagement.core.designsystem.HrTaskIcons
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Purple50

// Tema Warna (Sama seperti sebelumnya)
val PrimaryPurple = Color(0xFF7C5DFF)
val LightPurple = Color(0xFFEFE8FF)
val BackgroundGray = Color(0xFFF5F6FA)
val TextGray = Color(0xFF8A8A8A)
val BorderGray = Color(0xFFE0E0E0)

@Composable
fun CreateTaskScreen() {
    Scaffold(
        containerColor = BackgroundGray,
        topBar = { TopBar(title = "Create New Task") },
        bottomBar = { SubmitButton(text = "Create Task") }
    ) { paddingValues ->
        // Area Konten Utama berlatar putih
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(12.dp)
                .clip(RoundedCornerShape(8.dp)),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            ) {
                AttachmentSection()

                Spacer(modifier = Modifier.height(24.dp))

                FormFieldsSection()
            }
        }
    }
}

@Composable
fun TopBar(title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White) // Menyesuaikan dengan latar belakang abu-abu
            .padding(horizontal = 24.dp, vertical = 16.dp)
            .statusBarsPadding(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = { /* TODO: Handle Back */ },
            modifier = Modifier
                .size(32.dp)
                .background(
                    Purple50,
                    CircleShape
                )
        ) {
            Icon(
                painter = painterResource(HrTaskIcons.arrowBack),
                contentDescription = "Back",
                tint = HRTaskManagementTheme.colorScheme.primary
            )
        }

        Text(
            text = title,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.size(40.dp))
    }
}

@Composable
fun AttachmentSection() {
    Column {
        Text(
            text = "Attachment",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Format should be in .pdf .jpeg .png less than 5MB",
            fontSize = 10.sp,
            color = TextGray
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            repeat(3) {
                SquareUploadBox(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun SquareUploadBox(modifier: Modifier = Modifier) {
    val stroke = Stroke(
        width = 4f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(15f, 15f), 0f)
    )
    val dashColor = PrimaryPurple.copy(alpha = 0.3f)

    Box(
        modifier = modifier
            .aspectRatio(1f) // Memastikan bentuknya selalu persegi
            .background(Color(0xFFF9F8FF), RoundedCornerShape(8.dp))
            .drawBehind {
                drawRoundRect(
                    color = dashColor,
                    style = stroke,
                    cornerRadius = CornerRadius(8.dp.toPx())
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(HrTaskIcons.upload),
            contentDescription = "Upload",
            tint = PrimaryPurple,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun FormFieldsSection() {
    Column {
        CustomInputField(
            label = "Task Title",
            placeholder = "Enter Task Title",
            leadingIcon = painterResource(HrTaskIcons.title),
            trailingIcon = null
        )

        Spacer(modifier = Modifier.height(16.dp))

        CustomInputField(
            label = "Task Description",
            placeholder = "Enter Task Description",
            leadingIcon = null,
            trailingIcon = null,
            isMultiline = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        CustomInputField(
            label = "Assign To",
            placeholder = "Select Member",
            leadingIcon = painterResource(HrTaskIcons.userId),
            trailingIcon = Icons.Default.KeyboardArrowDown
        )

        Spacer(modifier = Modifier.height(16.dp))

        CustomInputField(
            label = "Priority",
            placeholder = "Select Priority",
            leadingIcon = painterResource(HrTaskIcons.selectedLayer),
            trailingIcon = Icons.Default.KeyboardArrowDown
        )

        Spacer(modifier = Modifier.height(16.dp))

        CustomInputField(
            label = "Difficulty",
            placeholder = "Select Difficulty",
            leadingIcon = painterResource(HrTaskIcons.difficult),
            trailingIcon = Icons.Default.KeyboardArrowDown
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomInputField(
    label: String,
    placeholder: String,
    leadingIcon: Painter?,
    trailingIcon: ImageVector?,
    isMultiline: Boolean = false
) {
    Column {
        Text(
            text = label,
            fontSize = 12.sp,
            color = TextGray,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = "",
            onValueChange = { },
            placeholder = {
                Text(text = placeholder, color = TextGray, fontSize = 14.sp)
            },
            leadingIcon = if (leadingIcon != null) {
                { Icon(painter = leadingIcon, contentDescription = null, tint = PrimaryPurple) }
            } else null,
            trailingIcon = if (trailingIcon != null) {
                { Icon(imageVector = trailingIcon, contentDescription = null, tint = TextGray) }
            } else null,
            modifier = Modifier
                .fillMaxWidth()
                .height(if (isMultiline) 120.dp else 56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = BorderGray,
                focusedBorderColor = PrimaryPurple,
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = Color.Transparent
            ),
            singleLine = !isMultiline,
            maxLines = if (isMultiline) 5 else 1
        )
    }
}

@Composable
fun SubmitButton(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(16.dp)
    ) {
        Button(
            onClick = { /* TODO: Handle Submit */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC4B5FD)) // Warna ungu pastel (terang)
        ) {
            Text(
                text = text,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CreateNewTaskPreview() {
    HRTaskManagementTheme {
        CreateTaskScreen()
    }
}