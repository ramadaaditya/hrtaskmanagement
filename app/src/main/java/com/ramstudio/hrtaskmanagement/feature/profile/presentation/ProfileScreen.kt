package com.ramstudio.hrtaskmanagement.feature.profile.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ramstudio.hrtaskmanagement.core.designsystem.HrTaskIcons
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme

// Tema Warna
val PrimaryPurple = Color(0xFF7C5DFF)
val PurpleGradientStart = Color(0xFF9B84FF)
val BackgroundWhite = Color(0xFFFFFFFF)
val CardBackground = Color(0xFFF2F5F8)
val TextGray = Color(0xFF8A8A8A)
val RedLogout = Color(0xFFFF4B4B)
val VerifiedBlue = Color(0xFF3D5AFE)

@Composable
fun MyProfileScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(PurpleGradientStart, PrimaryPurple)
                    )
                )
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 150.dp)
                .background(
                    color = BackgroundWhite,
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            ProfileTopBar()

            Spacer(modifier = Modifier.height(24.dp))

            ProfileHeaderInfo()

            Spacer(modifier = Modifier.height(24.dp))

            SectionTitle(title = "CONTACT")
            MenuCard {
                MenuItem(
                    icon = painterResource(HrTaskIcons.sms),
                    text = "Tonald@gmail.com",
                    showChevron = false
                )
                MenuItem(
                    icon = painterResource(HrTaskIcons.location),
                    text = "Taman Anggrek",
                    showChevron = false
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Account Section
            SectionTitle(title = "ACCOUNT")
            MenuCard {
                MenuItem(
                    icon = painterResource(HrTaskIcons.person),
                    text = "Personal Data"
                )
                MenuItem(
                    icon = painterResource(HrTaskIcons.folder),
                    text = "Office Assets"
                )
                MenuItem(
                    icon = painterResource(HrTaskIcons.payroll),
                    text = "Payroll & Tax"
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Settings Section
            SectionTitle(title = "SETTINGS")
            MenuCard {
                MenuItem(
                    icon = painterResource(HrTaskIcons.setting),
                    text = "Change Password"
                )
                MenuItem(
                    icon = painterResource(HrTaskIcons.versioning),
                    text = "Versioning"
                )
                MenuItem(
                    icon = painterResource(HrTaskIcons.faq),
                    text = "FAQ and Help"
                )
                MenuItem(
                    icon = painterResource(HrTaskIcons.logout),
                    text = "Logout",
                    iconTint = RedLogout,
                    textColor = RedLogout
                )
            }

            Spacer(modifier = Modifier.height(40.dp)) // Extra padding di bawah
        }
    }
}

@Composable
fun ProfileTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = { /* TODO: Handle Back */ },
            modifier = Modifier
                .size(32.dp)
                .background(Color.White, CircleShape)
        ) {
            Icon(
                painter = painterResource(HrTaskIcons.arrowBack),
                contentDescription = "Back",
                tint = PrimaryPurple
            )
        }

        Text(
            text = "My Profile",
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color.White
        )

        // Spacer kosong agar text benar-benar di tengah
        Spacer(modifier = Modifier.size(40.dp))
    }
}

@Composable
fun ProfileHeaderInfo() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = android.R.drawable.ic_menu_camera), // TODO: Ganti dengan R.drawable.avatar_anda
            contentDescription = "Profile Avatar",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(24.dp)) // Bentuk Rounded Square seperti desain
                .background(Color.LightGray) // Placeholder color
                .border(4.dp, Color.White, RoundedCornerShape(24.dp))
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Tonald Drump",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color.Black
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                imageVector = Icons.Default.Verified,
                contentDescription = "Verified",
                tint = VerifiedBlue,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Role
        Text(
            text = "Junior Full Stack Developer",
            fontSize = 14.sp,
            color = PrimaryPurple,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        color = TextGray,
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
    )
}

@Composable
fun MenuCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(CardBackground)
            .padding(vertical = 8.dp) // Padding internal card atas & bawah
    ) {
        content()
    }
}

@Composable
fun MenuItem(
    icon: Painter,
    text: String,
    iconTint: Color = PrimaryPurple,
    textColor: Color = Color.Black,
    showChevron: Boolean = true
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* TODO: Handle Click */ }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = text,
            color = textColor,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )

        if (showChevron) {
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Go",
                tint = TextGray.copy(alpha = 0.5f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview
@Composable
private fun MyProfilePreview() {
    HRTaskManagementTheme {
        MyProfileScreen()
    }
}