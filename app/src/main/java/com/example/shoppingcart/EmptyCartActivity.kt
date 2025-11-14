package com.example.shoppingcart

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class EmptyCartActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_empty_cart)
        
        val btnStartShopping = findViewById<Button>(R.id.btnStartShopping)
        
        btnStartShopping.setOnClickListener {
            // Navigate to Product Details screen
            val intent = Intent(this, ProductDetailsActivity::class.java)
            startActivity(intent)
        }
    }
}

