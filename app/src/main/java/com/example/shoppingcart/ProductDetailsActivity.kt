package com.example.shoppingcart

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductDetailsActivity : AppCompatActivity() {
    
    private lateinit var tvPrice: TextView
    private lateinit var btnAddToCart: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_details)
        
        tvPrice = findViewById(R.id.tvPrice)
        btnAddToCart = findViewById(R.id.btnAddToCart)
        
        // პროდუქტის ფასი
        val productPrice = 120
        tvPrice.text = "$${productPrice}"
        
        // Add To Cart ღილაკზე დაჭერისას
        btnAddToCart.setOnClickListener {
            // Intent-ის შექმნა და ფასის გადაცემა putExtra() მეთოდით
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra("PRODUCT_PRICE", productPrice)
            intent.putExtra("PRODUCT_NAME", "Oil")
            startActivity(intent)
        }
    }
}

