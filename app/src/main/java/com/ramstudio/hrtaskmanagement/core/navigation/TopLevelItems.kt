package com.ramstudio.hrtaskmanagement.core.navigation

import androidx.annotation.StringRes
import com.ramstudio.hrtaskmanagement.R
import com.ramstudio.hrtaskmanagement.core.designsystem.HrTaskIcons
import com.ramstudio.hrtaskmanagement.feature.attendance.navigation.AttendanceNavKey
import com.ramstudio.hrtaskmanagement.feature.dashboard.navigation.DashboardNavKey
import com.ramstudio.hrtaskmanagement.feature.expense.navigation.ExpenseNavKey
import com.ramstudio.hrtaskmanagement.feature.leave.navigation.LeaveNavKey
import com.ramstudio.hrtaskmanagement.feature.task.navigation.TaskNavKey

data class TopLevelNavItem(
    val unselectedIcon: Int,
    val selectedIcon: Int,
    @StringRes val titleTextId: Int
)

val DASHBOARD = TopLevelNavItem(
    selectedIcon = HrTaskIcons.selectedHome,
    unselectedIcon = HrTaskIcons.unSelectedHome,
    titleTextId = R.string.dashboard
)

val ATTENDANCE = TopLevelNavItem(
    selectedIcon = HrTaskIcons.selectedCalendar,
    unselectedIcon = HrTaskIcons.unSelectedCalendar,
    titleTextId = R.string.attendance
)

val TASK = TopLevelNavItem(
    selectedIcon = HrTaskIcons.selectedNote,
    unselectedIcon = HrTaskIcons.unSelectedNote,
    titleTextId = R.string.note
)

val EXPENSE = TopLevelNavItem(
    selectedIcon = HrTaskIcons.selectedReceipt,
    unselectedIcon = HrTaskIcons.unSelectedReceipt,
    titleTextId = R.string.receipt
)

val LEAVE = TopLevelNavItem(
    selectedIcon = HrTaskIcons.selectedReceipt,
    unselectedIcon = HrTaskIcons.unSelectedReceipt,
    titleTextId = R.string.receipt
)

val TOP_LEVEL_NAV_ITEMS = mapOf(
    DashboardNavKey to DASHBOARD,
    AttendanceNavKey to ATTENDANCE,
    TaskNavKey to TASK,
    ExpenseNavKey to EXPENSE,
    LeaveNavKey to LEAVE,
)