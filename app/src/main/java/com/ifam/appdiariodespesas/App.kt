package com.ifam.appdiariodespesas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ifam.appdiariodespesas.ui.components.ExpenseListScreen
import com.ifam.appdiariodespesas.vm.ExpenseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(vm: ExpenseViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Diário de Despesas") })
        }
    ) { contentPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
        ) {
            ExpenseListScreen(vm = vm)
        }
    }
}
