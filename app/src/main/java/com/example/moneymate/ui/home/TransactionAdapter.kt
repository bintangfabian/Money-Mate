package com.example.moneymate.ui.home

import android.graphics.PorterDuff
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.moneymate.R
import com.example.moneymate.data.local.Transaction
import com.example.moneymate.databinding.ItemTransactionBinding
import com.example.moneymate.utils.CategoryHelper
import com.example.moneymate.utils.MoneyFormatter

class TransactionAdapter :
    ListAdapter<Transaction, TransactionAdapter.VH>(DIFF) {

    class VH(val binding: ItemTransactionBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemTransactionBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val tx = getItem(position)
        val ctx = holder.binding.root.context
        holder.binding.tvTitle.text = tx.title
        holder.binding.tvCategory.text = tx.category
        holder.binding.tvAmount.text = MoneyFormatter.formatSigned(tx.amount, tx.type)
        val color = ContextCompat.getColor(
            ctx,
            if (tx.type == "income") R.color.colorIncome else R.color.colorExpense
        )
        holder.binding.tvAmount.setTextColor(color)

        val bgColor = ContextCompat.getColor(ctx, CategoryHelper.colorFor(tx.category))
        holder.binding.iconBg.background.mutate().setColorFilter(bgColor, PorterDuff.Mode.SRC_IN)
        holder.binding.ivIcon.setImageResource(CategoryHelper.iconFor(tx.category))
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Transaction>() {
            override fun areItemsTheSame(oldItem: Transaction, newItem: Transaction) =
                oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Transaction, newItem: Transaction) =
                oldItem == newItem
        }
    }
}
