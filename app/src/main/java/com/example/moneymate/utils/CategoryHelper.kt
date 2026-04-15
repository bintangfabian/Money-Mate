package com.example.moneymate.utils

import com.example.moneymate.R

object CategoryHelper {
    fun colorFor(category: String): Int = when (category) {
        "Transportasi" -> R.color.colorTransport
        "Shopping" -> R.color.colorShopping
        "Uang Saku" -> R.color.colorUangSaku
        "Makanan" -> R.color.colorMakanan
        "Kebutuhan" -> R.color.colorKebutuhan
        "Keinginan" -> R.color.colorKeinginan
        "Tabungan" -> R.color.colorTabungan
        else -> R.color.colorPrimary
    }

    fun iconFor(category: String): Int = when (category) {
        "Transportasi" -> R.drawable.ic_transport
        "Shopping" -> R.drawable.ic_shopping
        "Uang Saku" -> R.drawable.ic_money
        "Makanan" -> R.drawable.ic_money
        "Kebutuhan" -> R.drawable.ic_house
        "Keinginan" -> R.drawable.ic_star
        "Tabungan" -> R.drawable.ic_savings
        else -> R.drawable.ic_wallet
    }
}
