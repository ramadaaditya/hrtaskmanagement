package com.ramstudio.hrtaskmanagement.feature.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SignUpUiState(
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val phoneNumber: String = "",
    val isRememberMe: Boolean = false,
    val companyId: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,

    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val phoneNumberError: String? = null,
    val companyIdError: String? = null,
)

sealed interface SignUpEvent {
    data class OnEmailChanged(val email: String) : SignUpEvent
    data class OnPasswordChanged(val password: String) : SignUpEvent
    data class OnConfirmPasswordChanged(val confirmPassword: String) : SignUpEvent
    data class OnPhoneNumberChanged(val phoneNumber: String) : SignUpEvent
    data class OnRememberMeChanged(val isRememberMe: Boolean) : SignUpEvent
    data class OnCompanyIdChanged(val companyId: String) : SignUpEvent

    object OnTogglePasswordVisibility : SignUpEvent
    object OnDismissErrorDialog : SignUpEvent

    object OnSignUpSubmit : SignUpEvent
    object OnSignInClick : SignUpEvent
    object OnPrivacyPolicyClick : SignUpEvent

}


sealed interface SignUpUiEffect {
    object NavigateToSignIn : SignUpUiEffect
    object NavigateToPrivacyPolicy : SignUpUiEffect
    data class ShowSnackbar(val message: String) : SignUpUiEffect
}

@HiltViewModel
class SignUpViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState: StateFlow<SignUpUiState> = _uiState.asStateFlow()

    private val _uiEffect = Channel<SignUpUiEffect>()
    val uiEffect = _uiEffect.receiveAsFlow()

    fun onEvent(event: SignUpEvent) {
        when (event) {
            is SignUpEvent.OnCompanyIdChanged -> {
                _uiState.update { it.copy(companyId = event.companyId, companyIdError = null) }
            }

            is SignUpEvent.OnConfirmPasswordChanged -> {
                _uiState.update {
                    it.copy(
                        confirmPassword = event.confirmPassword,
                        confirmPasswordError = null
                    )
                }
            }

            is SignUpEvent.OnEmailChanged -> {
                _uiState.update { it.copy(email = event.email, emailError = null) }
            }

            is SignUpEvent.OnPasswordChanged -> {
                _uiState.update { it.copy(password = event.password, passwordError = null) }
            }

            is SignUpEvent.OnPhoneNumberChanged -> {
                _uiState.update {
                    it.copy(
                        phoneNumber = event.phoneNumber,
                        phoneNumberError = null
                    )
                }
            }

            is SignUpEvent.OnRememberMeChanged -> {
                _uiState.update { it.copy(isRememberMe = event.isRememberMe) }
            }

            SignUpEvent.OnPrivacyPolicyClick -> {
                viewModelScope.launch {
                    _uiEffect.send(SignUpUiEffect.NavigateToPrivacyPolicy)
                }

            }

            SignUpEvent.OnSignInClick -> {
                viewModelScope.launch {
                    _uiEffect.send(SignUpUiEffect.NavigateToSignIn)
                }
            }

            SignUpEvent.OnDismissErrorDialog -> {
//                Ini harus diurus nanti
            }

            SignUpEvent.OnSignUpSubmit -> {
                signUpSubmit()
            }

            SignUpEvent.OnTogglePasswordVisibility -> {
                _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            }
        }
    }

    fun signUpSubmit() {

    }

}
