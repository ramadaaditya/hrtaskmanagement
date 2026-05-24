package com.ramstudio.hrtaskmanagement.feature.dashboard

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

// 1. Data murni (hanya berisi data yang akan ditampilkan)
data class UserProfileData(
    val name: String,
    val role: String,
    val isVerified: Boolean,
    val avatarUrl: String
)

// 2. Sealed Interface untuk membungkus kondisi layar
sealed interface DashboardUiState {
    object Loading : DashboardUiState // Layar sedang memuat
    data class Success(val data: UserProfileData) : DashboardUiState // Berhasil, bawa datanya
    data class Error(val message: String) : DashboardUiState // Gagal, bawa pesannya
}

@HiltViewModel
class DashboardViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()
}

