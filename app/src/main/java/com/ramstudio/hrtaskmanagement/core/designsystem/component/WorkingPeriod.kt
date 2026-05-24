package com.ramstudio.hrtaskmanagement.core.designsystem.component

import androidx.compose.animation.core.EaseInOutCubic
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.AccentContainer
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.ChartGridAlt
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.HRTaskManagementTheme
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.PageBackground
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextSecondary
import com.ramstudio.hrtaskmanagement.core.designsystem.theme.TextTitle
import ir.ehsannarmani.compose_charts.LineChart
import ir.ehsannarmani.compose_charts.models.AnimationMode
import ir.ehsannarmani.compose_charts.models.DividerProperties
import ir.ehsannarmani.compose_charts.models.DotProperties
import ir.ehsannarmani.compose_charts.models.DrawStyle
import ir.ehsannarmani.compose_charts.models.GridProperties
import ir.ehsannarmani.compose_charts.models.HorizontalIndicatorProperties
import ir.ehsannarmani.compose_charts.models.LabelHelperProperties
import ir.ehsannarmani.compose_charts.models.LabelProperties
import ir.ehsannarmani.compose_charts.models.Line
import ir.ehsannarmani.compose_charts.models.PopupProperties
import ir.ehsannarmani.compose_charts.models.StrokeStyle


@Composable
fun WorkingPeriodCards(modifier: Modifier = Modifier) {

    // ✅ Data Y-axis
    val values = listOf(40.0, 38.0, 41.0, 46.0, 40.0)
    val primaryColor = MaterialTheme.colorScheme.primary
    val surfaceColor = MaterialTheme.colorScheme.surface

    // ✅ Label X-axis
    val xLabels = listOf("May", "Jun", "Jul", "Aug", "Sept")

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {

            // ── Header ──
            Text(
                text = "Working Period",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextTitle
            )
            Text(
                text = "Average your working period",
                fontSize = 13.sp,
                color = TextSecondary,
                modifier = Modifier.padding(top = 2.dp, bottom = 16.dp)
            )

            // ── Chart ──
            LineChart(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),

                data = remember {
                    listOf(
                        Line(
                            label = "Working Hours",
                            values = values,

                            // ✅ Warna garis ungu solid
                            color = SolidColor(primaryColor),

                            // ✅ Area gradient di bawah garis
                            firstGradientFillColor = primaryColor.copy(alpha = 0.4f),
                            secondGradientFillColor = surfaceColor,

                            // ✅ Garis melengkung seperti di gambar
                            curvedEdges = true,

                            // ✅ Ketebalan garis
                            drawStyle = DrawStyle.Stroke(width = 2.5.dp),

                            // ✅ Dot di setiap titik
                            dotProperties = DotProperties(
                                enabled = true,
                                color = SolidColor(surfaceColor),
                                strokeColor = SolidColor(AccentContainer),
                                radius = 6.dp,
                                strokeWidth = 3.dp
                            ),

                            // ✅ Animasi masuk
                            strokeAnimationSpec = tween(
                                durationMillis = 1500,
                                easing = EaseInOutCubic
                            ),
                            gradientAnimationDelay = 800,
                        )
                    )
                },

                // ✅ Range Y-axis: 20 - 60
                minValue = 20.0,
                maxValue = 60.0,

                // ✅ Label X-axis (May, Jun, Jul, Aug, Sept)
                labelHelperProperties = LabelHelperProperties(enabled = false),
                labelProperties = LabelProperties(
                    enabled = true,
                    textStyle = TextStyle(
                        fontSize = 12.sp,
                        color = TextSecondary
                    ),
                    labels = xLabels
                ),

                // ✅ Grid horizontal dashed
                gridProperties = GridProperties(
                    enabled = true,
                    xAxisProperties = GridProperties.AxisProperties(
                        enabled = true,
                        style = StrokeStyle.Dashed(
                            intervals = floatArrayOf(8f, 6f)
                        ),
                        color = SolidColor(ChartGridAlt),
                        thickness = 1.dp,
                        lineCount = 5,
                    ),
                    yAxisProperties = GridProperties.AxisProperties(
                        enabled = false,

                        )
                ),

                // ✅ Indikator (popup saat tap)
                indicatorProperties = HorizontalIndicatorProperties(
                    enabled = true,
                    textStyle = TextStyle(
                        fontSize = 11.sp,
                        color = TextSecondary
                    ),
                    contentBuilder = { value -> "${value.toInt()} hrs" }
                ),

                // ✅ Popup saat titik di-tap
                popupProperties = PopupProperties(
                    enabled = true,
                    mode = PopupProperties.Mode.PointMode(),
//
                    textStyle = TextStyle(
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextTitle
                    ),

                    containerColor = MaterialTheme.colorScheme.surface,

                    // 🔥 ini yang penting
                    contentBuilder = { popup ->
                        "${popup.value.toInt()} hrs"
                    }
                ),

                // ✅ Sembunyikan garis axis tepi
                dividerProperties = DividerProperties(
                    enabled = false
                ),

                animationMode = AnimationMode.Together()
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F6FA)
@Composable
private fun WorkingPeriodCardsPreview() {
    HRTaskManagementTheme {
        Surface(color = PageBackground) {
            WorkingPeriodCards()
        }
    }
}
