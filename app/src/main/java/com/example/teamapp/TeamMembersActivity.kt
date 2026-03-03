package com.example.teamapp

import android.content.Intent
import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class TeamMembersActivity : AppCompatActivity() {

    private lateinit var listViewMembers: ListView
    private val members = listOf(
        "Akshai S",
        "Chinnakarupusamy",
        "Janathanan"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_team_members)

        listViewMembers = findViewById(R.id.listViewMembers)
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            members
        )
        listViewMembers.adapter = adapter

        // Register ListView for context menu
        registerForContextMenu(listViewMembers)
    }

    // Create context menu on long press
    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        if (v?.id == R.id.listViewMembers) {
            menuInflater.inflate(R.menu.context_menu, menu)
        }
    }

    // Handle context menu item click
    override fun onContextItemSelected(item: MenuItem): Boolean {
        val info = item.menuInfo as AdapterView.AdapterContextMenuInfo
        val memberName = members[info.position]

        return when (item.itemId) {
            R.id.ctx_view_profile -> {
                val intent = Intent(this, MemberDescriptionActivity::class.java)
                intent.putExtra("member_name", memberName)
                intent.putExtra("view_type", "profile")
                startActivity(intent)
                true
            }
            R.id.ctx_view_description -> {
                val intent = Intent(this, MemberDescriptionActivity::class.java)
                intent.putExtra("member_name", memberName)
                intent.putExtra("view_type", "description")
                startActivity(intent)
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }

    // Option menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.option_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_about_us -> {
                startActivity(Intent(this, AboutUsActivity::class.java))
                true
            }
            R.id.menu_team_details -> {
                startActivity(Intent(this, TeamDetailsActivity::class.java))
                true
            }
            R.id.menu_team_members -> true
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