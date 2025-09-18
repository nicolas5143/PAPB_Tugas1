package com.example.pengenalanjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pengenalanjetpackcompose.ui.theme.PengenalanJetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PengenalanJetpackComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // We call the interactive composable here
                    InteractiveGreeting(
                        name = "Nicolas", // You can change this to your name
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun InteractiveGreeting(name: String, modifier: Modifier = Modifier) {
    // creating a variable that Compose can "remember".
    var currentText by remember { mutableStateOf("Hello World") }

    // Column arranges the Text and Button vertically.
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // This Text displays whatever is inside our 'currentText' state variable.
        Text(
            text = currentText
        )

        // 2. BUTTON: The button that triggers the change.
        Button(
            // 3. ACTION: When clicked, update the state variable.
            onClick = {
                currentText = "Hello $name!" // Compose sees this change and redraws the Text.
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Press Me")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PengenalanJetpackComposeTheme {
        InteractiveGreeting(name = "Ruben")
    }
}