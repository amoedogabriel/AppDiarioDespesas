package com.ifam.appdiariodespesas.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ifam.appdiariodespesas.vm.ExpenseViewModel
import java.util.*

@Composable
fun AddExpenseForm(
    vm: ExpenseViewModel,
    modifier: Modifier = Modifier
) {
    var description by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }

    val categories = listOf("Comida", "Transporte", "Lazer", "Outros")
    var expanded by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf(categories[0]) }

    Column(modifier = modifier) {

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Descrição") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )


        Row(modifier = Modifier.fillMaxWidth()) {

            OutlinedTextField(
                value = amountText,
                onValueChange = { amountText = it },
                label = { Text("Valor (ex: 15.50)") },
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )


            Box {
                Button(onClick = { expanded = !expanded }) {
                    Text(selectedCategory)
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    categories.forEach { cat ->
                        DropdownMenuItem(
                            text = { Text(cat) },
                            onClick = {
                                selectedCategory = cat
                                expanded = false
                            }
                        )
                    }
                }
            }
        }


        Button(
            onClick = {
                val normalized = amountText.replace(',', '.')
                val amount = normalized.toDoubleOrNull() ?: 0.0
                val now = Calendar.getInstance().timeInMillis

                if (description.isNotBlank() && amount > 0.0) {
                    vm.addExpense(
                        description.trim(),
                        amount,
                        selectedCategory,
                        now
                    )

                    description = ""
                    amountText = ""
                }
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Adicionar")
        }
    }
}
