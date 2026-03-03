package com.example.teamapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MemberDescriptionActivity : AppCompatActivity() {

    private lateinit var loadingProgressBar: ProgressBar
    private lateinit var contentScrollView: ScrollView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_member_description)

        // Enable up navigation
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        loadingProgressBar = findViewById(R.id.loadingProgressBar)
        contentScrollView = findViewById(R.id.contentScrollView)

        loadingProgressBar.visibility = View.VISIBLE
        contentScrollView.visibility = View.GONE

        Handler(Looper.getMainLooper()).postDelayed({
            val imgMember: ImageView = findViewById(R.id.imgMember)
            val txtMemberName: TextView = findViewById(R.id.txtMemberName)
            val txtMemberDescription: TextView = findViewById(R.id.txtMemberDescription)

            val name = intent.getStringExtra("member_name") ?: "Unknown Member"
            val viewType = intent.getStringExtra("view_type") ?: "profile"

            txtMemberName.text = name

            val description = when (name) {
                "Akshai S" -> {
                    imgMember.setImageResource(R.drawable.akshai)
                    if (viewType == "profile") {
                        "Akshai S – Team Lead, responsible for overall coordination and architecture."
                    } else {
                        "Akshai focuses on designing the core modules of the Home Inventory Management System, including navigation and user experience."
                    }
                }
                "Chinnakarupusamy" -> {
                    imgMember.setImageResource(R.drawable.chinna)
                    if (viewType == "profile") {
                        "Chinnakarupusamy – Backend and data handling specialist."
                    } else {
                        "Chinnakarupusamy manages data models, local storage, and ensures data consistency across the app."
                    }
                }
                "Janathanan" -> {
                    imgMember.setImageResource(R.drawable.jana)
                    if (viewType == "profile") {
                        "Janathanan – UI designer and frontend developer."
                    } else {
                        "Janathanan focuses on creating clean, user-friendly layouts and integrating UI with the inventory features."
                    }
                }
                else -> {
                    imgMember.setImageResource(R.drawable.ic_launcher_foreground)
                    "Member details not available."
                }
            }

            txtMemberDescription.text = description
            loadingProgressBar.visibility = View.GONE
            contentScrollView.visibility = View.VISIBLE
        }, 800)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.option_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            R.id.menu_about_us -> {
                startActivity(Intent(this, AboutUsActivity::class.java))
                true
            }
            R.id.menu_team_details -> {
                startActivity(Intent(this, TeamDetailsActivity::class.java))
                true
            }
            R.id.menu_team_members -> {
                startActivity(Intent(this, TeamMembersActivity::class.java))
                true
            }
            R.id.menu_project_description -> {
                startActivity(Intent(this, ProjectDescriptionActivity::class.java))
                true
            }
            R.id.menu_set_birthday -> {
                startActivity(Intent(this, SetBirthdayActivity::class.java))
                true
            }
            R.id.menu_friend_location -> {
                startActivity(Intent(this, FriendLocationActivity::class.java))
                true
            }
            R.id.menu_favorites -> {
                startActivity(Intent(this, FavoritesActivity::class.java))
                true
            }
            R.id.menu_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                true
            }
            R.id.menu_exit -> {
                showExitConfirmationDialog()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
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