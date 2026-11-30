package com.example.labdrawer

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import com.example.labdrawer.databinding.ActivityMainBinding // Adjust package name if needed

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var toggle: ActionBarDrawerToggle
    private var currentTitle = "Home"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. The toolbar becomes the app bar
        setSupportActionBar(binding.toolbar)

        // 2. Connect the hamburger icon to the drawer
        toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // 3. React to drawer menu clicks
        binding.navView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> showPage("Home")
                R.id.nav_profile -> showPage("Profile")
                R.id.nav_settings -> showPage("Settings")
            }
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // 4. First launch: show Home. After rotation: restore the title
        if (savedInstanceState == null) {
            showPage("Home")
            binding.navView.setCheckedItem(R.id.nav_home)
        } else {
            currentTitle = savedInstanceState.getString("TITLE") ?: "Home"
            supportActionBar?.title = currentTitle
        }

        // 5. Back button: close the drawer first
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    binding.drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    private fun showPage(title: String) {
        currentTitle = title
        supportActionBar?.title = title
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, PageFragment.newInstance(title))
            .commit()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("TITLE", currentTitle)
    }
}