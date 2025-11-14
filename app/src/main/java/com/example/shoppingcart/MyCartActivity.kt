package com.example.shoppingcart

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {
    
    private lateinit var tvItemPrice: TextView
    private lateinit var tvQuantity: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnIncrease: ImageButton
    private lateinit var btnDecrease: ImageButton
    private lateinit var btnDelete: ImageButton
    private lateinit var btnPlaceOrder: Button
    private lateinit var btnBack: ImageButton
    
    private var productPrice: Int = 0
    private var quantity: Int = 1
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)
        
        // View-ების ინიციალიზაცია
        tvItemPrice = findViewById(R.id.tvItemPrice)
        tvQuantity = findViewById(R.id.tvQuantity)
        tvTotal = findViewById(R.id.tvTotal)
        btnIncrease = findViewById(R.id.btnIncrease)
        btnDecrease = findViewById(R.id.btnDecrease)
        btnDelete = findViewById(R.id.btnDelete)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)
        btnBack = findViewById(R.id.btnBack)
        
        // Intent-დან ფასის მიღება getIntExtra() მეთოდით
        productPrice = intent.getIntExtra("PRODUCT_PRICE", 0)
        val productName = intent.getStringExtra("PRODUCT_NAME")
        
        // ფასის ჩვენება
        tvItemPrice.text = "$${productPrice}"
        tvQuantity.text = quantity.toString()
        updateTotal()
        
        // "+" ღილაკის ფუნქციონალი
        btnIncrease.setOnClickListener {
            quantity++
            tvQuantity.text = quantity.toString()
            updateTotal() // საერთო ფასის განახლება
        }
        
        // "-" ღილაკის ფუნქციონალი
        btnDecrease.setOnClickListener {
            if (quantity > 1) { // რაოდენობა არ უნდა ჩამოვიდეს 1-ზე ნაკლებზე
                quantity--
                tvQuantity.text = quantity.toString()
                updateTotal() // საერთო ფასის განახლება
            }
        }
        
        // Delete ღილაკი
        btnDelete.setOnClickListener {
            // კალათიდან წაშლა - დაბრუნება Empty Cart ეკრანზე
            val intent = Intent(this, EmptyCartActivity::class.java)
            startActivity(intent)
            finish()
        }
        
        // Place Order ღილაკი
        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, PaymentSuccessActivity::class.java)
            startActivity(intent)
        }
        
        // უკან დაბრუნების ღილაკი
        btnBack.setOnClickListener {
            finish()
        }
    }
    
    // საერთო ფასის დათვლის ფუნქცია
    private fun updateTotal() {
        val total = productPrice * quantity
        tvTotal.text = "$${total}"
    }
}

