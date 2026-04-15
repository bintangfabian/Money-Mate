package com.example.moneymate.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.moneymate.data.local.UserPreferences
import com.example.moneymate.databinding.FragmentHomeBinding
import com.example.moneymate.ui.TransactionViewModel
import com.example.moneymate.utils.MoneyFormatter

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TransactionViewModel by activityViewModels()
    private lateinit var adapter: TransactionAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = TransactionAdapter()
        binding.rvTransactions.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTransactions.adapter = adapter

        val user = UserPreferences(requireContext()).getUser()
        binding.tvUserName.text = user.name.ifBlank { "User" }

        viewModel.allTransactions.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list?.take(5).orEmpty())
        }
        viewModel.totalBalance.observe(viewLifecycleOwner) { balance ->
            binding.tvBalance.text = MoneyFormatter.format(balance ?: 0.0)
        }
        viewModel.totalIncome.observe(viewLifecycleOwner) { v ->
            binding.tvIncome.text = MoneyFormatter.format(v ?: 0.0)
        }
        viewModel.totalExpense.observe(viewLifecycleOwner) { v ->
            binding.tvExpense.text = MoneyFormatter.format(v ?: 0.0)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
