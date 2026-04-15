package com.example.moneymate.ui.statistics

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.moneymate.databinding.FragmentStatisticsBinding
import com.github.mikephil.charting.components.Legend
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class StatisticsFragment : Fragment() {
    private var _binding: FragmentStatisticsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatisticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPieChart()
        setupBarChart()
    }

    private fun setupPieChart() {
        val entries = listOf(
            PieEntry(50f, "Kebutuhan"),
            PieEntry(30f, "Keinginan"),
            PieEntry(20f, "Tabungan")
        )
        val ds = PieDataSet(entries, "").apply {
            colors = listOf(
                Color.parseColor("#E89B3A"),
                Color.parseColor("#D43A2F"),
                Color.parseColor("#7A4318")
            )
            setDrawValues(false)
            sliceSpace = 0f
        }
        binding.pieChart.apply {
            data = PieData(ds)
            holeRadius = 72f
            transparentCircleRadius = 0f
            description.isEnabled = false
            setDrawEntryLabels(false)
            setHoleColor(Color.WHITE)
            legend.isEnabled = false
            setTouchEnabled(false)
            invalidate()
        }
    }

    private fun setupBarChart() {
        val incomeColor = Color.parseColor("#3F1FD9")
        val expenseColor = Color.parseColor("#D63384")

        val income = listOf(
            BarEntry(0f, 50f), BarEntry(1f, 70f), BarEntry(2f, 40f),
            BarEntry(3f, 80f), BarEntry(4f, 60f), BarEntry(5f, 90f), BarEntry(6f, 30f)
        )
        val expense = listOf(
            BarEntry(0f, 30f), BarEntry(1f, 20f), BarEntry(2f, 60f),
            BarEntry(3f, 50f), BarEntry(4f, 80f), BarEntry(5f, 40f), BarEntry(6f, 20f)
        )

        val incomeSet = BarDataSet(income, "Income").apply {
            color = incomeColor
            setDrawValues(false)
        }
        val expenseSet = BarDataSet(expense, "Expenses").apply {
            color = expenseColor
            setDrawValues(false)
        }

        val groupSpace = 0.4f
        val barSpace = 0.05f
        val barWidth = 0.25f

        val data = BarData(incomeSet, expenseSet).apply {
            this.barWidth = barWidth
        }

        binding.barChart.apply {
            this.data = data
            description.isEnabled = false
            setFitBars(true)
            xAxis.valueFormatter = IndexAxisValueFormatter(listOf("Su", "Mo", "Tu", "We", "Th", "Fr", "Sa"))
            xAxis.granularity = 1f
            xAxis.setDrawGridLines(false)
            xAxis.position = com.github.mikephil.charting.components.XAxis.XAxisPosition.BOTTOM
            axisLeft.axisMinimum = 0f
            axisLeft.axisMaximum = 100f
            axisRight.isEnabled = false
            legend.isEnabled = false
            groupBars(0f, groupSpace, barSpace)
            invalidate()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
