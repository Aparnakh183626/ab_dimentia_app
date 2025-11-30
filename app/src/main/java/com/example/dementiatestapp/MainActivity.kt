package com.example.dementiatestapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dementiatestapp.ui.theme.AppTheme
import com.example.dementiatestapp.ui.navigation.AppNavHost
import com.example.dementiatestapp.ui.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val vm: MainViewModel = viewModel()   // <-- FIXED

            AppTheme {
                AppNavHost(vm = vm)               // <-- FIXED
            }
        }
    }
}
