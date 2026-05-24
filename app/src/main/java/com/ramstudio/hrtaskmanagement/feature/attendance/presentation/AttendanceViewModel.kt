package com.ramstudio.hrtaskmanagement.feature.attendance.presentation

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

data class AttendanceHistory(
    val date: String,
    val totalHours: String,
    val clockInOutTime: String
)

data class ClockInUiState(
    val todayHours: String = "00:00 Hrs",
    val thisPeriodHours: String = "32:00 Hrs",
    val isLoading: Boolean = false,
    val historyList: List<AttendanceHistory> = listOf(
        AttendanceHistory("27 September 2024", "08:00:00 hrs", "09:00 AM — 05:00 PM"),
        AttendanceHistory("26 September 2024", "08:00:00 hrs", "09:00 AM — 05:00 PM"),
        AttendanceHistory("25 September 2024", "08:10:00 hrs", "09:00 AM — 05:10 PM")
    )
)

@HiltViewModel
class AttendanceViewModel @Inject constructor(

) : ViewModel() {
    private val _uiState = MutableStateFlow(ClockInUiState())
    val uiState: StateFlow<ClockInUiState> = _uiState.asStateFlow()




}