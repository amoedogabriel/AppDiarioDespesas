package com.ifam.appdiariodespesas.util

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

object FormatUtils {
    private val nf: NumberFormat = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
    private val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    fun formatCurrency(value: Double): String = nf.format(value)
    fun formatDate(millis: Long): String = sdf.format(Date(millis))
}
