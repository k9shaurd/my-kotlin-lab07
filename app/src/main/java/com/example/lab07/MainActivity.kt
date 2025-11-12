package com.example.lab07

import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var tvSelectedItem: TextView
    private lateinit var listView: ListView
    private lateinit var btnGoToGrid: Button

    private val items = arrayOf(
        "Pikachu",
        "Charizard",
        "Bulbasaur",
        "Squirtle",
        "Gengar",
        "Lucario",
        "Snorlax"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvSelectedItem = findViewById(R.id.tv_selected_item)
        listView = findViewById(R.id.list_view)
        btnGoToGrid = findViewById(R.id.btn_go_to_grid)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            items
        )
        listView.adapter = adapter

        listView.onItemClickListener = AdapterView.OnItemClickListener { parent, view, position, id ->

            val selectedItem = parent.getItemAtPosition(position) as String

            tvSelectedItem.text = "Ваш покемон: $selectedItem"
            Toast.makeText(applicationContext, selectedItem, Toast.LENGTH_SHORT).show()
        }

        btnGoToGrid.setOnClickListener {
            val intent = Intent(this, GridViewActivity::class.java)
            startActivity(intent)
        }
    }
}