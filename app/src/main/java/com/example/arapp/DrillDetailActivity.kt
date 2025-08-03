package com.example.arapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DrillDetailActivity : AppCompatActivity() {

    private lateinit var drill: Drill

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_drill_detail)

        // Get the selected drill from intent with proper error handling
        drill = intent.getParcelableExtra("selected_drill") ?: run {
            Toast.makeText(this, "No drill data received", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        setupViews()
        setupClickListeners()
    }

    private fun setupViews() {
        try {
            findViewById<ImageView>(R.id.drillDetailImage).setImageResource(drill.imageResourceId)
            findViewById<TextView>(R.id.drillDetailName).text = drill.name
            findViewById<TextView>(R.id.drillDetailDescription).text = drill.description
            findViewById<TextView>(R.id.drillDetailTips).text = drill.tips

            // Set up action bar
            supportActionBar?.title = drill.name
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
        } catch (e: Exception) {
            Toast.makeText(this, "Error displaying drill details", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun setupClickListeners() {
        findViewById<Button>(R.id.startArButton).setOnClickListener {
            try {
                val intent = Intent(this, ARActivity::class.java)
                intent.putExtra("selected_drill", drill)
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "Error launching AR activity", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
