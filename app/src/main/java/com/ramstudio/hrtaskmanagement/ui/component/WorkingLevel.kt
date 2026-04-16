package com.ramstudio.hrtaskmanagement.ui.component


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import ir.ehsannarmani.compose_charts.ColumnChart
import ir.ehsannarmani.compose_charts.models.AnimationMode
import ir.ehsannarmani.compose_charts.models.BarProperties
import ir.ehsannarmani.compose_charts.models.Bars
import ir.ehsannarmani.compose_charts.models.DividerProperties
import ir.ehsannarmani.compose_charts.models.GridProperties
import ir.ehsannarmani.compose_charts.models.LabelHelperProperties
import ir.ehsannarmani.compose_charts.models.LabelProperties
import ir.ehsannarmani.compose_charts.models.StrokeStyle

@Composable
fun WorkingLevelCard(modifier: Modifier = Modifier) {

    // ✅ Konfigurasi Warna
    val purpleColor = Color(0xFF8B5CF6)
    val grayBarColor = Color(0xFFEBEBEB)
    val textPrimaryColor = Color(0xFF1A1A2E)
    val textSecondaryColor = Color(0xFF9E9E9E)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {

            // ── Header ──
            Text(
                text = "Working Level",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = textPrimaryColor
            )
            Text(
                text = "Your story point so far",
                fontSize = 13.sp,
                color = textSecondaryColor,
                modifier = Modifier.padding(top = 2.dp, bottom = 16.dp)
            )

            // ── Chart ──
            ColumnChart(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),

                data = remember {
                    listOf(
                        Bars(
                            label = "Sprint 1",
                            values = listOf(
                                Bars.Data(
                                    value = 80.0,
                                    color = SolidColor(grayBarColor)
                                ),
                            ),
                        ),
                        Bars(
                            label = "Sprint 2",
                            values = listOf(
                                Bars.Data(
                                    value = 100.0,
                                    color = SolidColor(grayBarColor)
                                ),
                            ),
                        ),
                        Bars(
                            label = "Sprint 3",
                            values = listOf(
                                Bars.Data(
                                    value = 108.0,
                                    color = SolidColor(grayBarColor)
                                ),
                            ),
                        ),
                        Bars(
                            // ✅ Highlight Bar (Ungu)
                            label = "Sprint 4",
                            values = listOf(
                                Bars.Data(
                                    value = 120.0,
                                    color = SolidColor(purpleColor)
                                ),
                            ),
                        ),
                        Bars(
                            label = "Sprint 5",
                            values = listOf(
                                Bars.Data(
                                    value = 130.0,
                                    color = SolidColor(grayBarColor)
                                )
                            ),
                        )
                    )
                },

                // ✅ Bar Properties untuk ketebalan dan ujung melengkung
                barProperties = BarProperties(
                    thickness = 24.dp,
                    spacing = 20.dp,
                    cornerRadius = Bars.Data.Radius.Circular(radius = 10.dp)
                ),

                // ✅ Range Y-axis: 80 - 130
                minValue = 0.0,
                maxValue = 130.0,

                // ✅ Label Y-axis (Sebelah Kiri: 80, 90, 100, dll)
                labelHelperProperties = LabelHelperProperties(
                    enabled = false,
                ),

                // ✅ Label X-axis (Di Bawah: Sprint 1, Sprint 2, dll)
                labelProperties = LabelProperties(
                    enabled = true,
                    textStyle = TextStyle(
                        fontSize = 12.sp,
                        color = textSecondaryColor
                    )
                ),

                // ✅ Grid horizontal dashed
                gridProperties = GridProperties(
                    enabled = true,
                    xAxisProperties = GridProperties.AxisProperties(
                        enabled = true,
                        style = StrokeStyle.Dashed(
                            intervals = floatArrayOf(12f, 12f)
                        ),
                        color = SolidColor(Color(0xFFEEF0F4)),
                        thickness = 1.dp
                    ),
                    yAxisProperties = GridProperties.AxisProperties(
                        enabled = false,

                        )
                ),

                // ✅ Sembunyikan garis pinggir chart (axis divider)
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
private fun WorkingLevelCardPreview() {
    Surface(color = Color(0xFFF5F6FA)) {
        WorkingLevelCard()
    }
}