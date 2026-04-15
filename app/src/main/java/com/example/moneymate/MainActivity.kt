package com.example.moneymate

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.example.moneymate.databinding.ActivityMainBinding
import com.example.moneymate.ui.scan.ScanActivity

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHost = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHost.navController

        binding.navHome.setOnClickListener { navigate(R.id.homeFragment) }
        binding.navStats.setOnClickListener { navigate(R.id.statisticsFragment) }
        binding.navNotif.setOnClickListener { navigate(R.id.notificationsFragment) }
        binding.navProfile.setOnClickListener { navigate(R.id.profileFragment) }
        binding.navFab.setOnClickListener {
            startActivity(Intent(this, ScanActivity::class.java))
        }

        navController.addOnDestinationChangedListener { _, destination, _ ->
            updateSelection(destination.id)
        }
    }

    private fun navigate(destId: Int) {
        if (navController.currentDestination?.id != destId) {
            navController.navigate(destId)
        }
    }

    private fun updateSelection(destId: Int) {
        val primary = ContextCompat.getColor(this, R.color.colorPrimary)
        val secondary = ContextCompat.getColor(this, R.color.colorTextSecondary)

        val items = listOf(
            Triple(R.id.homeFragment, binding.iconHome, binding.labelHome),
            Triple(R.id.statisticsFragment, binding.iconStats, binding.labelStats),
            Triple(R.id.notificationsFragment, binding.iconNotif, binding.labelNotif),
            Triple(R.id.profileFragment, binding.iconProfile, binding.labelProfile)
        )

        items.forEach { (id, icon, label) ->
            val color = if (id == destId) primary else secondary
            icon.setColorFilter(color)
            label.setTextColor(color)
        }
    }
}
