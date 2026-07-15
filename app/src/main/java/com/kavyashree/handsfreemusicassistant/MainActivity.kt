package com.kavyashree.handsfreemusicassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MusicAssistantScreen()
        }
    }
}

@Composable
fun MusicAssistantScreen() {
    var selectedMinutes by remember { mutableIntStateOf(15) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hands-Free Music Assistant",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Choose Session Duration",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = { selectedMinutes = 15 },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (selectedMinutes == 15) "15 Minutes ✓" else "15 Minutes")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { selectedMinutes = 30 },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (selectedMinutes == 30) "30 Minutes ✓" else "30 Minutes")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { selectedMinutes = 60 },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (selectedMinutes == 60) "60 Minutes ✓" else "60 Minutes")
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Text("Start Session")
        }
    }
}

