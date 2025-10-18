package com.example.tp04

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class FruitAdapter(private val context: Context, private val fruits: List<Fruit>) :
    ArrayAdapter<Fruit>(context, 0, fruits) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.fruit_item, parent, false)

        val fruit = fruits[position]
        view.findViewById<TextView>(R.id.fruitName).text = fruit.nom
        view.findViewById<TextView>(R.id.fruitCalories).text = "Calories : ${fruit.calories}"

        return view
    }
}


