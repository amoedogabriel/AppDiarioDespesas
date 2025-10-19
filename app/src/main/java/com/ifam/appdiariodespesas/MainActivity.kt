package com.ifam.appdiariodespesas


import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ifam.appdiariodespesas.ui.theme.AppTheme
import com.ifam.appdiariodespesas.vm.ExpenseViewModel
import com.ifam.appdiariodespesas.vm.ExpenseViewModelFactory



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {

                val factory = ExpenseViewModelFactory(application as Application)
                val vm: ExpenseViewModel = viewModel(factory = factory)
                App(vm = vm)
            }
        }
    }
}