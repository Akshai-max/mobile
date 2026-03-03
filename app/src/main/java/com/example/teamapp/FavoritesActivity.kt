package com.example.teamapp

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class FavoritesActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private val favoriteList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorites)

        dbHelper = DatabaseHelper(this)
        val editFavorite = findViewById<EditText>(R.id.editFavorite)
        val btnAddFavorite = findViewById<Button>(R.id.btnAddFavorite)
        val btnClearFavorites = findViewById<Button>(R.id.btnClearFavorites)
        listView = findViewById(R.id.listViewFavorites)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, favoriteList)
        listView.adapter = adapter

        loadFavorites()

        btnAddFavorite.setOnClickListener {
            val text = editFavorite.text.toString()
            if (text.isNotEmpty()) {
                dbHelper.addFavorite(text)
                editFavorite.text.clear()
                loadFavorites()
                Toast.makeText(this, "Added to SQLite!", Toast.LENGTH_SHORT).show()
            }
        }

        btnClearFavorites.setOnClickListener {
            dbHelper.clearAll()
            loadFavorites()
        }
    }

    private fun loadFavorites() {
        favoriteList.clear()
        favoriteList.addAll(dbHelper.getAllFavorites())
        adapter.notifyDataSetChanged()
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
            R.id.menu_favorites -> true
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

    class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "FavoritesDB", null, 1) {
        override fun onCreate(db: SQLiteDatabase) {
            db.execSQL("CREATE TABLE favorites (id INTEGER PRIMARY KEY AUTOINCREMENT, item TEXT)")
        }

        override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            db.execSQL("DROP TABLE IF EXISTS favorites")
            onCreate(db)
        }

        fun addFavorite(item: String) {
            val db = writableDatabase
            val values = ContentValues().apply { put("item", item) }
            db.insert("favorites", null, values)
        }

        fun getAllFavorites(): List<String> {
            val list = mutableListOf<String>()
            val db = readableDatabase
            val cursor = db.rawQuery("SELECT item FROM favorites", null)
            if (cursor.moveToFirst()) {
                do {
                    list.add(cursor.getString(0))
                } while (cursor.moveToNext())
            }
            cursor.close()
            return list
        }

        fun clearAll() {
            val db = writableDatabase
            db.delete("favorites", null, null)
        }
    }
}
