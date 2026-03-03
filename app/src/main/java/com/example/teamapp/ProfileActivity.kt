package com.example.teamapp

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class ProfileActivity : AppCompatActivity() {

    private val database = FirebaseDatabase.getInstance().getReference("personal_details")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val editName = findViewById<EditText>(R.id.editProfileName)
        val editEmail = findViewById<EditText>(R.id.editProfileEmail)
        val btnSave = findViewById<Button>(R.id.btnSaveProfile)
        val txtDisplay = findViewById<TextView>(R.id.txtProfileDisplay)

        btnSave.setOnClickListener {
            val name = editName.text.toString()
            val email = editEmail.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty()) {
                val details = mapOf("name" to name, "email" to email)
                database.setValue(details).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(this, "Details saved to Firebase!", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this, "Failed to save: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        // Retrieve data
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val name = snapshot.child("name").getValue(String::class.java)
                val email = snapshot.child("email").getValue(String::class.java)
                if (name != null && email != null) {
                    txtDisplay.text = "Name: $name\nEmail: $email"
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@ProfileActivity, "Failed to load: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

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
            R.id.menu_profile -> true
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