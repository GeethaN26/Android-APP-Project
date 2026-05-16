package com.example.suryasaktii1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(text = "SURYA SHAKTI DASHBOARD")

        Spacer(modifier = Modifier.height(12.dp))

        Card {
            Text(
                text = "Solar Generation: 18.6 kWh",
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card {
            Text(
                text = "Consumption: 25.8 kWh",
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card {
            Text(
                text = "Battery: 63%",
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card {
            Text(
                text = "Savings: ₹1080",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}