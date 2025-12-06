package com.example.coffee

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)


        val coffeeName = intent.getStringExtra("coffeeName") ?: "Caffe Mocha"
        val coffeeSize = intent.getStringExtra("coffeeSize") ?: "Medium"
        val coffeePrice = intent.getStringExtra("coffeePrice") ?: "$ 4.53"


        val orderItemText = findViewById<TextView>(R.id.textOrderItem)
        val orderDetailsText = findViewById<TextView>(R.id.textOrderDetails)
        val itemPriceText = findViewById<TextView>(R.id.textItemPrice)
        val totalPriceText = findViewById<TextView>(R.id.textTotalPrice)
        val deliverButton = findViewById<Button>(R.id.buttonDeliver)
        val pickupButton = findViewById<Button>(R.id.buttonPickup)
        val orderButton = findViewById<Button>(R.id.buttonOrder)
        val editAddressButton = findViewById<Button>(R.id.buttonEditAddress)
        val originalDeliveryText = findViewById<TextView>(R.id.textOriginalDelivery)
        val addressCard = findViewById<android.widget.LinearLayout>(R.id.addressCard)
        val deliveryAddressText = findViewById<TextView>(R.id.textDeliveryAddress)


        originalDeliveryText.paintFlags = originalDeliveryText.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG


        orderItemText.text = coffeeName
        orderDetailsText.text = "$coffeeSize • Deep Foam"
        itemPriceText.text = coffeePrice


        val priceString = coffeePrice.replace("$", "").trim()
        val priceValue = try {
            priceString.toDouble()
        } catch (e: NumberFormatException) {
            4.53
        }
        val totalPrice = priceValue + 1.0
        totalPriceText.text = String.format("$%.2f", totalPrice)


        deliverButton.setOnClickListener {

            deliverButton.setBackgroundColor(0xFF8B4513.toInt()) // Brown
            deliverButton.setTextColor(0xFFFFFFFF.toInt()) // White

            pickupButton.setBackgroundColor(0xFFF5F5F5.toInt()) // Light gray
            pickupButton.setTextColor(0xFF666666.toInt()) // Dark gray


            addressCard.visibility = android.view.View.VISIBLE
            deliveryAddressText.visibility = android.view.View.VISIBLE
        }

        pickupButton.setOnClickListener {

            pickupButton.setBackgroundColor(0xFF8B4513.toInt()) // Brown
            pickupButton.setTextColor(0xFFFFFFFF.toInt()) // White

            deliverButton.setBackgroundColor(0xFFF5F5F5.toInt()) // Light gray
            deliverButton.setTextColor(0xFF666666.toInt()) // Dark gray


            addressCard.visibility = android.view.View.GONE
            deliveryAddressText.visibility = android.view.View.GONE
        }


        deliverButton.setBackgroundColor(0xFF8B4513.toInt())
        deliverButton.setTextColor(0xFFFFFFFF.toInt())


        editAddressButton.setOnClickListener {
            Toast.makeText(this, "Edit Address clicked", Toast.LENGTH_SHORT).show()
        }


        orderButton.setOnClickListener {

            Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_LONG).show()


            val intent = Intent(this, OnboardingActivity::class.java)


            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK

            startActivity(intent)


            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)


            finish()
        }
    }
}