package com.ramstudio.hrtaskmanagement.feature.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ramstudio.hrtaskmanagement.R
import com.ramstudio.hrtaskmanagement.core.designsystem.HrTaskIcons
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme

@Composable
fun SignUpScreenRoute(
    viewModel: SignUpViewModel = hiltViewModel(),
    onNavigateToLogin: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.uiEffect.collect { effect ->
            when (effect) {
                SignUpUiEffect.NavigateToSignIn -> onNavigateToLogin()
                SignUpUiEffect.NavigateToPrivacyPolicy -> Unit
                is SignUpUiEffect.ShowSnackbar -> Unit
            }
        }
    }

    SignUpContent(
        uiState = uiState,
        onEvent = viewModel::onEvent
    )
}

@Composable
fun SignUpContent(
    uiState: SignUpUiState,
    onEvent: (SignUpEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(32.dp))
        Image(
            painter = painterResource(R.drawable.work_mate_logo),
            contentDescription = null,
            modifier = Modifier.size(56.dp)
        )
        Spacer(Modifier.height(10.dp))
        Text(
            "Work Mate",
            style = HRTaskManagementTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Register Using Your Credentials",
            style = HRTaskManagementTheme.typography.labelMedium,
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = uiState.email,
            onValueChange = { onEvent(SignUpEvent.OnEmailChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Email") },
            placeholder = { Text("My Email") },
            leadingIcon = {
                Icon(
                    painter = painterResource(HrTaskIcons.email),
                    contentDescription = "Email Icon",
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = uiState.phoneNumber,
            onValueChange = { onEvent(SignUpEvent.OnPhoneNumberChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Phone Number") },
            placeholder = { Text("My Phone Number") },
            leadingIcon = {
                Icon(
                    painter = painterResource(HrTaskIcons.phone),
                    contentDescription = "Phone Icon",
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = uiState.companyId,
            onValueChange = { onEvent(SignUpEvent.OnCompanyIdChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Company ID") },
            placeholder = { Text("Enter Company ID") },
            leadingIcon = {
                Icon(
                    painter = painterResource(HrTaskIcons.userId),
                    contentDescription = "Company ID Icon",
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))


        OutlinedTextField(
            value = uiState.password,
            onValueChange = { onEvent(SignUpEvent.OnPasswordChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Password") }, placeholder = { Text("My Password") },
            leadingIcon = {
                Icon(
                    painter = painterResource(HrTaskIcons.fingerId),
                    contentDescription = "Password Icon",
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            trailingIcon = {
                val icon =
                    if (uiState.isPasswordVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff
                IconButton(onClick = { onEvent(SignUpEvent.OnTogglePasswordVisibility) }) {
                    Icon(
                        imageVector = icon,
                        contentDescription = "Toggle Password Visibility",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            },
            visualTransformation = if (uiState.isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = uiState.confirmPassword,
            onValueChange = { onEvent(SignUpEvent.OnConfirmPasswordChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Confirm Password") }, placeholder = { Text("Confirm My Password") },
            leadingIcon = {
                Icon(
                    painter = painterResource(HrTaskIcons.fingerId),
                    contentDescription = "Password Icon",
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            trailingIcon = {
                val icon =
                    if (uiState.isPasswordVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff
                IconButton(onClick = { onEvent(SignUpEvent.OnTogglePasswordVisibility) }) {
                    Icon(
                        imageVector = icon,
                        contentDescription = "Toggle Password Visibility",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            },
            visualTransformation = if (uiState.isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { onEvent(SignUpEvent.OnSignUpSubmit) },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
            shape = RoundedCornerShape(12.dp),
            enabled = !uiState.isLoading
        ) {
            Text(text = "Sign Up", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
        val annotatedStrings = buildAnnotatedString {
            append("Already have an account ? ")
            withStyle(
                style = SpanStyle(
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
            ) {
                append("Sign In Here")
            }
        }
        Spacer(modifier.height(12.dp))
        Text(
            text = annotatedStrings,
            fontSize = 12.sp,
            modifier = Modifier
                .clickable { onEvent(SignUpEvent.OnSignInClick) }
                .padding(bottom = 16.dp)
        )
        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp),
        ) {
            // Sign Up Text
            val annotatedString = buildAnnotatedString {
                append("by signing up i agree to the ")
                withStyle(
                    style = SpanStyle(
                        color = MaterialTheme.colorScheme.primary,
                    )
                ) {
                    append("Terms of service ")
                }
                append("and ")
                withStyle(
                    style = SpanStyle(
                        color = MaterialTheme.colorScheme.primary,
                    )
                ) {
                    append("Privacy policy")
                }
            }
            Text(
                text = annotatedString,
                fontSize = 12.sp,
                modifier = Modifier
                    .clickable { onEvent(SignUpEvent.OnPrivacyPolicyClick) },
                textAlign = TextAlign.Center
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
private fun SignUpContentPreview() {
    HRTaskManagementTheme {
        SignUpContent(
            uiState = SignUpUiState(),
            onEvent = {}
        )
    }
}
