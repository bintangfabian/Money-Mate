package com.example.moneymate.utils

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

object MoneyFormatter {
    private val symbols = DecimalFormatSymbols(Locale.GERMAN).apply {
        groupingSeparator = '.'
        decimalSeparator = ','
    }
    private val formatter = DecimalFormat("#,##0", symbols)

    fun format(amount: Double): String = "Rp ${formatter.format(amount)}"

    fun formatSigned(amount: Double, type: String): String {
        val prefix = if (type == "income") "+" else "-"
        return "$prefix Rp ${formatter.format(amount)}"
    }
}
