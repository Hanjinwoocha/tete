package com.example.tete

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderDetailsActivity : AppCompatActivity() {

    private lateinit var tvCustomer: TextView
    private lateinit var tvProduct: TextView
    private lateinit var tvQuantity: TextView
    private lateinit var btnConfirm: Button
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orderdetails)

        tvCustomer = findViewById(R.id.tvCustomer)
        tvProduct  = findViewById(R.id.tvProduct)
        tvQuantity = findViewById(R.id.tvQuantity)
        btnConfirm = findViewById(R.id.btnConfirm)
        btnBack    = findViewById(R.id.btnBack)

        val order = intent.getSerializableExtra("ORDER") as? Order
        if (order != null) {
            tvCustomer.text = "Customer: ${order.customerName}"
            tvProduct.text  = "Product: ${order.productName}"
            tvQuantity.text = "Quantity: ${order.quantity}"
        }

        btnConfirm.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("ORDER", order)
            startActivity(intent)
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
