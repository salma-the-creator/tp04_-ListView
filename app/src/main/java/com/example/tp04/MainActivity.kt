package com.example.tp04

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val fruits = listOf(
            Fruit("Orange", 47, R.drawable.orange),
            Fruit("Pomme", 52, R.drawable.pomme),
            Fruit("Banane", 89, R.drawable.banane)
        )

        val adapter = FruitAdapter(this, fruits)
        val listView: ListView = findViewById(R.id.listView)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val fruit = fruits[position]
            Toast.makeText(this, "Vous avez choisi : ${fruit.nom}", Toast.LENGTH_SHORT).show()
        }
    }
}
