package fr.groupmaker.marina.wear

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.ChipDefaults
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MarinalfaWearApp() }
    }
}

@Composable
fun MarinalfaWearApp() {
    MaterialTheme {
        var pings by remember { mutableIntStateOf(0) }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF0C2540)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Marinalfa ⚓",
                    color = Color(0xFFFBBF24),
                    style = MaterialTheme.typography.title2
                )
                Text(
                    text = if (pings == 0) "Hello watch !" else "Pings : $pings",
                    color = Color(0xFFE6EEF7),
                    style = MaterialTheme.typography.body2
                )
                Chip(
                    onClick = { pings++ },
                    label = { Text("Ping") },
                    colors = ChipDefaults.primaryChipColors()
                )
            }
        }
    }
}
