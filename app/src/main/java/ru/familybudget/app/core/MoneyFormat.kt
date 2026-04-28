package ru.familybudget.app.core

import java.text.NumberFormat
import java.util.Locale

object MoneyFormat {
    private val locale = Locale.forLanguageTag("ru-RU")

    fun formatRubles(value: Long): String {
        val nf = NumberFormat.getNumberInstance(locale)
        nf.maximumFractionDigits = 0
        nf.minimumFractionDigits = 0
        return nf.format(value) + " ₽"
    }

    /** Парсит ввод суммы без копеек из строки. */
    fun parseAmount(raw: String): Long {
        val digits =
            raw
                .replace("\u00A0", "")
                .replace(' ', '')
                .filter { it.isDigit() }
                .take(12)
        return digits.toLongOrNull() ?: 0L
    }

    /** Отображает число без разделителей для редактирования. */
    fun amountToEditString(value: Long): String = if (value == 0L) "" else value.toString()
}
