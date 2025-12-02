package com.example.weather.ui.screens

import androidx.compose.material3.HorizontalDivider
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.weather.R

@Composable
fun ComplexScreen(navController: NavController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)) // Nền trắng xám nhẹ
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            // --- Tiêu đề ---
            Text(
                text = "Karachi",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF212121)
            )
            Text(
                text = "MONDAY 7:00 AM",
                fontSize = 18.sp,
                color = Color(0xFF757575)
            )

            Spacer(Modifier.height(20.dp))

            // --- Ảnh thời tiết ---
            Image(
                painter = painterResource(id = R.drawable.ic_sun_cloud_1),
                contentDescription = "Weather Icon",
                modifier = Modifier.size(180.dp)
            )

            Spacer(Modifier.height(12.dp))

            // --- Nhiệt độ và mô tả ---
            Text(
                text = "22°C",
                fontSize = 46.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF212121)
            )
            Text(
                text = "PARTLY CLOUDY",
                fontSize = 16.sp,
                color = Color(0xFF9E9E9E)
            )

            Spacer(Modifier.height(20.dp))
            HorizontalDivider(color = Color(0xFFE0E0E0))
            Spacer(Modifier.height(20.dp))

            // --- Thông tin chi tiết với icon ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    WeatherDetail(icon = R.drawable.ic_sunrise, label = "Sunrise", value = "7:00 AM")
                    WeatherDetail(icon = R.drawable.ic_wind, label = "Wind", value = "4 m/s")
                    WeatherDetail(icon = R.drawable.ic_pressure, label = "Pressure", value = "1013 hPa")
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    WeatherDetail(icon = R.drawable.ic_sunset, label = "Sunset", value = "6:10 PM")
                    WeatherDetail(icon = R.drawable.ic_humidity, label = "Humidity", value = "65%")
                    WeatherDetail(icon = R.drawable.ic_temp, label = "Feels Like", value = "23°C")
                }
            }

            Spacer(Modifier.height(30.dp))
            HorizontalDivider(color = Color(0xFFE0E0E0))
            Spacer(Modifier.height(16.dp))

            // --- Dự báo 3 ngày ---
            Text(
                text = "3-DAY FORECAST",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF212121)
            )
            Spacer(Modifier.height(8.dp))

            ForecastItem("Tuesday", R.drawable.ic_sun, "24°C / 18°C")
            ForecastItem("Wednesday", R.drawable.ic_sun_cloud, "26°C / 19°C")
            ForecastItem("Thursday", R.drawable.ic_rain, "22°C / 17°C")

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun WeatherDetail(icon: Int, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = icon),
            contentDescription = label,
            modifier = Modifier.size(28.dp)
        )
        Spacer(Modifier.width(12.dp))
        Column {
            Text(
                text = label.uppercase(),
                fontSize = 14.sp,
                color = Color(0xFF757575)
            )
            Text(
                text = value,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF212121)
            )
        }
    }
}

@Composable
fun ForecastItem(day: String, icon: Int, temp: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(day, fontSize = 16.sp, color = Color(0xFF212121))
        Image(
            painter = painterResource(id = icon),
            contentDescription = day,
            modifier = Modifier.size(32.dp)
        )
        Text(temp, fontSize = 16.sp, color = Color(0xFF424242))
    }
}
