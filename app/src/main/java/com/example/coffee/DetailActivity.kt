package com.example.coffee

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.TextView

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)


        val buyNowButton = findViewById<Button>(R.id.buttonBuyNow)


        val sizeRadioGroup = findViewById<RadioGroup>(R.id.radioGroupSize)
        val priceTextView = findViewById<TextView>(R.id.textPrice)


        sizeRadioGroup.check(R.id.radioMedium)


        sizeRadioGroup.setOnCheckedChangeListener { group, checkedId ->
            when (checkedId) {
                R.id.radioSmall -> priceTextView.text = "$ 3.53"
                R.id.radioMedium -> priceTextView.text = "$ 4.53"
                R.id.radioLarge -> priceTextView.text = "$ 5.53"
            }
        }


        buyNowButton.setOnClickListener {

            val selectedSize = when (sizeRadioGroup.checkedRadioButtonId) {
                R.id.radioSmall -> "Small"
                R.id.radioMedium -> "Medium"
                R.id.radioLarge -> "Large"
                else -> "Medium"
            }


            val price = priceTextView.text.toString()


            val intent = Intent(this, OrderActivity::class.java)


            intent.putExtra("coffeeName", "Caffe Mocha")
            intent.putExtra("coffeeSize", selectedSize)
            intent.putExtra("coffeePrice", price)

            startActivity(intent)


            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}