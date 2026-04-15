package com.example.moneymate.ui.expense

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.moneymate.R
import com.example.moneymate.data.local.Transaction
import com.example.moneymate.databinding.FragmentAddExpenseBinding
import com.example.moneymate.ui.TransactionViewModel

class AddExpenseFragment : Fragment() {
    private var _binding: FragmentAddExpenseBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TransactionViewModel by activityViewModels()

    private var amount: String = "0"
    private var selectedCategory: String = "Kebutuhan"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddExpenseBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        listOf("7" to binding.btn7, "8" to binding.btn8, "9" to binding.btn9,
            "4" to binding.btn4, "5" to binding.btn5, "6" to binding.btn6,
            "1" to binding.btn1, "2" to binding.btn2, "3" to binding.btn3,
            "0" to binding.btn0).forEach { (digit, btn) ->
            btn.setOnClickListener { append(digit) }
        }

        binding.btnBack.setOnClickListener { backspace() }

        binding.pillKebutuhan.setOnClickListener { selectCategory("Kebutuhan") }
        binding.pillKeinginan.setOnClickListener { selectCategory("Keinginan") }
        binding.pillTabungan.setOnClickListener { selectCategory("Tabungan") }

        binding.btnSave.setOnClickListener { save() }

        updateAmount()
    }

    private fun append(digit: String) {
        amount = if (amount == "0") digit else amount + digit
        updateAmount()
    }

    private fun backspace() {
        amount = if (amount.length <= 1) "0" else amount.dropLast(1)
        updateAmount()
    }

    private fun updateAmount() {
        binding.tvAmount.text = amount
    }

    private fun selectCategory(cat: String) {
        selectedCategory = cat
        val sel = R.drawable.bg_category_selected

        binding.pillKebutuhan.setBackgroundResource(if (cat == "Kebutuhan") sel else 0)
        binding.pillKeinginan.setBackgroundResource(if (cat == "Keinginan") sel else 0)
        binding.pillTabungan.setBackgroundResource(if (cat == "Tabungan") sel else 0)
    }

    private fun save() {
        val value = amount.toDoubleOrNull() ?: 0.0
        if (value <= 0.0) return
        val tx = Transaction(
            title = selectedCategory,
            amount = value,
            category = selectedCategory,
            type = "expense",
            date = System.currentTimeMillis(),
            note = ""
        )
        viewModel.insert(tx)
        findNavController().navigate(R.id.homeFragment)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
