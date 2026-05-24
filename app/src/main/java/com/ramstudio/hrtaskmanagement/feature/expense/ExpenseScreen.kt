package com.ramstudio.hrtaskmanagement.feature.expense

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ramstudio.hrtaskmanagement.R
import com.ramstudio.hrtaskmanagement.core.designsystem.HrTaskIcons
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.ChipBackground
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Error600
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PageBackground
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PurpleGradientStart
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Success600
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.SurfaceMuted
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextPrimary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextSecondary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.Warning600

// --- STATE & MODEL ---

data class ExpenseItem(
    val id: String,
    val date: String,
    val type: String,
    val amount: String
)

data class ExpenseSummary(
    val total: String,
    val review: String,
    val approved: String,
    val period: String
)

data class ExpenseFilter(
    val name: String,
    val count: Int
)

data class ExpenseUiState(
    val summary: ExpenseSummary = ExpenseSummary(
        total = "$1010",
        review = "$455",
        approved = "$555",
        period = "Period 1 Jan 2024 - 30 Dec 2024"
    ),
    val selectedFilter: String = "Review",
    val filters: List<ExpenseFilter> = listOf(
        ExpenseFilter("Review", 3),
        ExpenseFilter("Approved", 2),
        ExpenseFilter("Rejected", 2)
    ),
    val expenseList: List<ExpenseItem> = listOf(
        ExpenseItem("1", "27 September 2024", "E-Learning", "$55"),
        ExpenseItem("2", "24 September 2024", "E-Learning", "$55"),
        ExpenseItem("3", "21 September 2024", "E-Learning", "$55")
    )
)


@Composable
fun ExpenseScreenRoute(
    // viewModel: ExpenseViewModel = hiltViewModel()
) {
    // val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val uiState = ExpenseUiState()

    ExpenseContent(
        uiState = uiState,
        onSubmitExpenseClick = { /* Handle Submit Expense */ },
        onFilterSelected = { /* viewModel.setFilter(it) */ }
    )
}

@Composable
fun ExpenseContent(
    uiState: ExpenseUiState,
    onSubmitExpenseClick: () -> Unit,
    onFilterSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        containerColor = PageBackground,
        bottomBar = {
            // Fixed Bottom Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PageBackground)
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                Button(
                    onClick = onSubmitExpenseClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(25.dp)
                ) {
                    Text("Submit Expense", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            ExpenseHeaderBackground()

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 120.dp, bottom = 24.dp)
            ) {
                item {
                    ExpenseSummaryCard(uiState.summary, Modifier.padding(horizontal = 24.dp))
                    Spacer(modifier = Modifier.height(20.dp))
                }

                item {
                    ExpenseFilterRow(
                        filters = uiState.filters,
                        selectedFilter = uiState.selectedFilter,
                        onFilterSelected = onFilterSelected,
                        modifier = Modifier.padding(horizontal = 24.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Expense List
                items(uiState.expenseList) { expense ->
                    ExpenseItemCard(
                        expense = expense,
                        Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                    )
                }
            }
        }
    }
}

// --- REUSABLE COMPONENTS ---

@Composable
fun ExpenseHeaderBackground() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(PurpleGradientStart, MaterialTheme.colorScheme.primary)
                ),
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 36.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Expense Summary",
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = HRTaskManagementTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Claim your expenses here.",
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                    fontSize = 12.sp
                )
            }
        }


        Image(
            painter = painterResource(R.drawable.image_expense),
            contentDescription = "Expense Illustration",
            modifier = Modifier
                .size(100.dp)
                // 2. Posisikan ke Kanan Atas dari Box
                .align(Alignment.TopEnd)
                // 3. Geser posisi secara manual (x: geser horizontal, y: geser vertikal)
                // Angka ini bisa Anda ubah-ubah agar pas dengan margin bawaan gambar Anda
                .offset(x = 10.dp, y = 30.dp),
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
fun ExpenseSummaryCard(summary: ExpenseSummary, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {

        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                "Total Expense",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = TextPrimary
            )
            Text(summary.period, fontSize = 10.sp, color = TextSecondary)

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Total
                SummaryItemBox(
                    title = "Total",
                    amount = summary.total,
                    iconColor = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                // Review
                SummaryItemBox(
                    title = "Review",
                    amount = summary.review,
                    iconColor = Warning600,
                    modifier = Modifier.weight(1f)
                )
                // Approved
                SummaryItemBox(
                    title = "Approved",
                    amount = summary.approved,
                    iconColor = Success600,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun SummaryItemBox(title: String, amount: String, iconColor: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(SurfaceMuted, RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(
                        iconColor,
                        CircleShape
                    ) // Using Circle as fallback for the diamond shape
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = title, fontSize = 10.sp, color = TextSecondary)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = amount, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
    }
}

@Composable
fun ExpenseFilterRow(
    filters: List<ExpenseFilter>,
    selectedFilter: String,
    onFilterSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        filters.forEach { filter ->
            val isSelected = filter.name == selectedFilter
            val bgColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent
            val textColor = if (isSelected) MaterialTheme.colorScheme.onPrimary else TextSecondary
            val badgeBg = if (isSelected) Error600 else ChipBackground
            val badgeTextColor =
                if (isSelected) MaterialTheme.colorScheme.onPrimary else TextSecondary

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(bgColor)
                    .then(
                        if (isSelected) Modifier else Modifier
                            .background(Color.Transparent)
                    )
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    filter.name,
                    color = textColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .background(badgeBg, CircleShape)
                        .padding(horizontal = 6.dp, vertical = 2.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        filter.count.toString(),
                        color = badgeTextColor,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun ExpenseItemCard(expense: ExpenseItem, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(HrTaskIcons.unSelectedReceipt),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = expense.date,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Inner Content Box
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceMuted, RoundedCornerShape(12.dp))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Type", fontSize = 10.sp, color = TextSecondary)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = expense.type, fontSize = 14.sp, color = TextPrimary)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(text = "Total Expense", fontSize = 10.sp, color = TextSecondary)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = expense.amount,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExpenseScreenPreview() {
    MaterialTheme { ExpenseScreenRoute() }
}
