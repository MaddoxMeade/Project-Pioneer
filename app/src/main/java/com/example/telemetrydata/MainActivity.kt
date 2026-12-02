package com.example.telemetrydata

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.example.telemetrydata.ui.theme.TelemetryDataTheme
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val telemetry = generateTelemetry()
        val file = File(filesDir, "Telemetry.txt")
        file.writeText(telemetry)
        enableEdgeToEdge()
        try {
            assets.open("Telemetry")
            .bufferedReader()
            .use { it.readText() }
        }
        catch (e: java.io.IOException) {
        "Error loading telemetry: ${e.message}"
    }
        setContent {
            TelemetryDataTheme {
                TelemetryDataApp(telemetry)
            }
        }
    }
    private external fun generateTelemetry(): String
    companion object {
        init {
            System.loadLibrary("main")
        }
    }
}

@PreviewScreenSizes
@Composable
fun TelemetryDataApp(telemetry: String = "Preview Data") {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label,
                            modifier = Modifier.size(32.dp)
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Greeting(
                name = telemetry,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    HOME("Telemetry", R.drawable.ic_analytics),
    FAVORITES("Bluetooth", R.drawable.ic_settings_bluetooth),
    PROFILE("Settings", R.drawable.ic_settings_applications),
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Telemetry Data!\n$name",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TelemetryDataTheme {
        Greeting("Android")
    }
}