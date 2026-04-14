package com.example.climasyncapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.climasyncapp.components.SensorTag
import com.example.climasyncapp.ui.theme.ClimaSyncAppTheme

@Composable
fun ClimaScreen(){
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            modifier = Modifier.padding(top = 30.dp),
            text = "ClimaSync",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = colors.primary
        )
        Text(
            text = "Monitor de clima",
            color = colors.onBackground.copy(alpha = 0.6f)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SensorTag(
                modifier = Modifier.weight(1f),
                title = "Temperatura",
                value = 24.0,
                unit = "°C"
            )
            SensorTag(
                modifier = Modifier.weight(1f),
                title = "Humedad",
                value = 24.0,
                unit = "%"
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun ClimaScreenPreview(){
    ClimaSyncAppTheme {
        ClimaScreen()
    }
}