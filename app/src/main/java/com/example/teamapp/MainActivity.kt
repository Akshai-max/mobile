package com.example.teamapp

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.core.app.ActivityCompat

class MainActivity : AppCompatActivity() {

    private lateinit var editMindset: EditText
    private lateinit var txtLastMindset: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnPopupMenu: Button = findViewById(R.id.btnPopupMenu)
        btnPopupMenu.setOnClickListener { view ->
            showPopupMenu(view)
        }

        editMindset = findViewById(R.id.editMindset)
        txtLastMindset = findViewById(R.id.txtLastMindset)
        val btnSaveMindset: Button = findViewById(R.id.btnSaveMindset)

        // Load last mindset from SharedPref
        loadMindset()

        btnSaveMindset.setOnClickListener {
            saveMindset(editMindset.text.toString())
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    101
                )
            }
        }
    }

    private fun saveMindset(mindset: String) {
        val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString("last_mindset", mindset)
            apply()
        }
        txtLastMindset.text = "Last mindset: $mindset"
        Toast.makeText(this, "Mindset saved!", Toast.LENGTH_SHORT).show()
    }

    private fun loadMindset() {
        val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val lastMindset = sharedPref.getString("last_mindset", "Not set")
        txtLastMindset.text = "Last mindset: $lastMindset"
    }

    private fun showPopupMenu(anchor: android.view.View) {
        val popup = PopupMenu(this, anchor)
        popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.popup_team_members -> {
                    startActivity(Intent(this, TeamMembersActivity::class.java))
                    true
                }
                R.id.popup_project_info -> {
                    startActivity(Intent(this, ProjectDescriptionActivity::class.java))
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    // Option menu (Action Bar)
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.option_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.menu_about_us -> {
                startActivity(Intent(this, AboutUsActivity::class.java))
                return true
            }
            R.id.menu_team_details -> {
                startActivity(Intent(this, TeamDetailsActivity::class.java))
                return true
            }
            R.id.menu_team_members -> {
                startActivity(Intent(this, TeamMembersActivity::class.java))
                return true
            }
            R.id.menu_project_description -> {
                startActivity(Intent(this, ProjectDescriptionActivity::class.java))
                return true
            }
            R.id.menu_set_birthday -> {
                startActivity(Intent(this, SetBirthdayActivity::class.java))
                return true
            }
            R.id.menu_friend_location -> {
                startActivity(Intent(this, FriendLocationActivity::class.java))
                return true
            }
            R.id.menu_favorites -> {
                startActivity(Intent(this, FavoritesActivity::class.java))
                return true
            }
            R.id.menu_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                return true
            }
            R.id.menu_exit -> {
                showExitConfirmationDialog()
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }

    private fun showExitConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Exit")
            .setMessage("Are you sure you want to exit?")
            .setPositiveButton("Yes") { _, _ ->
                finishAffinity()
            }
            .setNegativeButton("No", null)
            .show()
    }
}