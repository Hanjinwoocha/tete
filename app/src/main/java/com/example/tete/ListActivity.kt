package com.example.tete

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ListActivity : AppCompatActivity() {

    private lateinit var listView: ListView

    companion object {
        val orderList = mutableListOf<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        listView = findViewById(R.id.listView)

        val order = intent.getSerializableExtra("ORDER") as? Order
        if (order != null) {
            val entry = "${order.customerName} - ${order.productName} - ${order.quantity}"
            orderList.add(entry)
        }

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            orderList
        )
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Selected: ${orderList[position]}", Toast.LENGTH_SHORT).show()
        }
    }
}
