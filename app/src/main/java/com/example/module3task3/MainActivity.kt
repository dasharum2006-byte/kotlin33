package com.example.module3task3

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.module3task3.ui.theme.Module3Task3Theme

class MainActivity : ComponentActivity() {

    //метод, который вызывается при создании Activity
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate()")
        enableEdgeToEdge()
        setContent {
            Module3Task3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Логирование жизненного цикла Activity\n\n" +
                                "Смотрите вывод в Logcat с TAG = $TAG\n" +
                                "Сворачивайте/разворачивайте приложение и меняйте ориентацию.",
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }

    //метод, который вызывается при появлении Activity на экране
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart()")
    }

    //метод, который вызывается перед началом взаимодействия с пользователем
    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume()")
    }

    //метод, который вызывается при потере фокуса Activity
    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause()")
    }

    //метод, который вызывается, когда Activity становится невидимой
    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop()")
    }

    //метод, который вызывается перед полным уничтожением Activity
    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy()")
    }

    companion object {
        //единый тег для всех сообщений в Logcat
        private const val TAG = "MainActivityLifecycle"
    }
}
