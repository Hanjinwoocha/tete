package com.example.tete

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etCustomerName: EditText
    private lateinit var etProductName: EditText
    private lateinit var etQuantity: EditText
    private lateinit var btnPlaceOrder: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etCustomerName = findViewById(R.id.etCustomerName)
        etProductName  = findViewById(R.id.etProductName)
        etQuantity     = findViewById(R.id.etQuantity)
        btnPlaceOrder  = findViewById(R.id.btnPlaceOrder)

        btnPlaceOrder.setOnClickListener {
            if (validateInputs()) {
                val customerName = etCustomerName.text.toString().trim()
                val productName  = etProductName.text.toString().trim()
                val quantity     = etQuantity.text.toString().trim().toInt()

                val order = Order(customerName, productName, quantity)

                val intent = Intent(this, OrderDetailsActivity::class.java)
                intent.putExtra("ORDER", order)
                startActivity(intent)
            }
        }
    }

    private fun validateInputs(): Boolean {
        val customerName = etCustomerName.text.toString().trim()
        val productName  = etProductName.text.toString().trim()
        val quantityStr  = etQuantity.text.toString().trim()

        if (customerName.isEmpty()) {
            etCustomerName.error = "Customer name is required"
            etCustomerName.requestFocus()
            return false
        }

        if (productName.isEmpty()) {
            etProductName.error = "Product name is required"
            etProductName.requestFocus()
            return false
        }

        if (quantityStr.isEmpty()) {
            etQuantity.error = "Quantity is required"
            etQuantity.requestFocus()
            return false
        }

        val quantity = quantityStr.toIntOrNull()
        if (quantity == null || quantity <= 0) {
            etQuantity.error = "Quantity must be a positive number"
            etQuantity.requestFocus()
            return false
        }

        return true
    }
}
