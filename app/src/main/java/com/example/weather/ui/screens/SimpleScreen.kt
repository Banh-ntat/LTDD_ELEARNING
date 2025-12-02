package com.example.weather.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
fun SimpleScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F2F2)) // nền trắng xám nhẹ
            .padding(vertical = 32.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        // ====== PHẦN 1: ĐỊA ĐIỂM & THỜI GIAN ======
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Karachi",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF212121)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "MONDAY 7:00 AM",
                fontSize = 18.sp,
                color = Color(0xFF757575)
            )
        }

        // ====== PHẦN 2: ICON THỜI TIẾT ======
        Image(
            painter = painterResource(id = R.drawable.ic_sun_cloud_1),
            contentDescription = "Weather Icon",
            modifier = Modifier.size(180.dp)
        )

        // ====== PHẦN 3: NHIỆT ĐỘ & LỜI CHÀO ======
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "22°C",
                fontSize = 54.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF212121)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "GOOD MORNING",
                fontSize = 15.sp,
                color = Color(0xFF9E9E9E)
            )
            Text(
                text = "WASIM",
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF212121)
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // ====== PHẦN 4: THÔNG TIN NGẮN ======
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            WeatherInfo(
                iconRes = R.drawable.ic_sunrise,
                label = "SUNRISE",
                value = "7:00 AM"
            )
            WeatherInfo(
                iconRes = R.drawable.ic_wind,
                label = "WIND",
                value = "4 m/s"
            )
            WeatherInfo(
                iconRes = R.drawable.ic_temp,
                label = "FEELS LIKE",
                value = "23°"
            )
        }

        // ====== PHẦN 5: DỰ BÁO 3 NGÀY ======
        Spacer(Modifier.height(32.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "3-DAY FORECAST",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF212121)
            )
            Spacer(Modifier.height(12.dp))

            ForecastRow("Tuesday", R.drawable.ic_sun, "24°C / 18°C")
            ForecastRow("Wednesday", R.drawable.ic_sun_cloud, "26°C / 19°C")
            ForecastRow("Thursday", R.drawable.ic_rain, "22°C / 17°C")
        }
    }
}

@Composable
fun WeatherInfo(iconRes: Int, label: String, value: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = label,
            modifier = Modifier.size(32.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            fontSize = 15.sp,
            color = Color(0xFF616161)
        )
        Text(
            text = value,
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF212121),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun ForecastRow(day: String, icon: Int, temp: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = day,
            fontSize = 16.sp,
            color = Color(0xFF424242)
        )
        Image(
            painter = painterResource(id = icon),
            contentDescription = day,
            modifier = Modifier.size(32.dp)
        )
        Text(
            text = temp,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF212121)
        )
    }
}
