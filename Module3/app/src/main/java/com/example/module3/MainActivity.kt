package com.example.module3 //

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.module3.ui.theme.Module3Theme // <-- имя темы = <ИмяПроекта>Theme

/* ЗАДАНИЕ 3: логирование жизненного цикла + запуск остальных заданий */
@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
class MainActivity : ComponentActivity() {

    private val TAG = "MainActivity"   // единый TAG для всех сообщений

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        enableEdgeToEdge()
        setContent {
            Module3Theme {
                // Задание 6: класс размера окна определяется в Activity
                val windowSizeClass = calculateWindowSizeClass(this)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        TaskHost(windowSizeClass.widthSizeClass)
                    }
                }
            }
        }
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy") }
}

// Переключатель между заданиями 1, 2, 4, 5, 6 (для удобства скриншотов)
@Composable
fun TaskHost(widthSizeClass: WindowWidthSizeClass) {
    var task by rememberSaveable { mutableIntStateOf(1) }
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf(1, 2, 4, 5, 6).forEach { t ->
                TextButton(onClick = { task = t }) {
                    Text(if (t == task) "[Зад. $t]" else "Зад. $t")
                }
            }
        }
        Box(modifier = Modifier.weight(1f)) {
            when (task) {
                1 -> CardListScreen()
                2 -> ThemeDemoScreen()
                4 -> CounterScreen()
                5 -> AppNavigation()
                6 -> AdaptiveScreen(widthSizeClass)
            }
        }
    }
}
