package com.example.sportsapp // IMPORTANT: Replace with your actual package name

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Get a reference to the NavHostFragment (the container for all screens)
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        // 2. Get the NavController from the host.
        val navController = navHostFragment.navController

        // 3. Find the BottomNavigationView by its ID.
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav_view)

        // 4. Connect the BottomNavigationView to the NavController.
        // Tapping an item will now automatically navigate to the corresponding fragment ID.
        bottomNav.setupWithNavController(navController)
    }
}