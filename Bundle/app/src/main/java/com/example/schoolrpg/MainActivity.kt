package com.example.schoolrpg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    var xp by remember { mutableStateOf("30") }
    var energy by remember { mutableStateOf(4) }
    var confidence by remember { mutableStateOf(3) }
    var comment by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Школьное RPG", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        Text("XP: 0 (заглушка для MVP)")
        Spacer(Modifier.height(16.dp))
        Card {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Добавить день", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = xp, onValueChange = { xp = it }, label = { Text("XP заработано") })
                Spacer(Modifier.height(8.dp))
                Row {
                    Text("Энергия: $energy")
                    Spacer(Modifier.width(16.dp))
                    Button(onClick = { if (energy < 5) energy++ }) { Text("+") }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { if (energy > 1) energy-- }) { Text("-") }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = comment, onValueChange = { comment = it }, label = { Text("Комментарий") })
                Spacer(Modifier.height(8.dp))
                Button(onClick = {
                    // In full project this would save to Room via ViewModel
                    xp = "0"
                    comment = ""
                }) {
                    Text("Сохранить день")
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Журнал (пустой в этом скелете)", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        LazyColumn { }
    }
}
