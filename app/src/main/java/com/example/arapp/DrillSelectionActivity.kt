package com.example.arapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DrillSelectionActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var drillAdapter: DrillAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_drill_selection)

        recyclerView = findViewById(R.id.drillRecyclerView)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val drills = createMockDrills()

        drillAdapter = DrillAdapter(drills) { drill ->
            // Handle drill item click
            val intent = Intent(this, DrillDetailActivity::class.java)
            intent.putExtra("selected_drill", drill)
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = drillAdapter
    }

    private fun createMockDrills(): List<Drill> {
        return listOf(
            Drill(
                id = 1,
                name = "Basic Drill Practice",
                description = "Perfect for beginners learning fundamental drilling techniques. This drill focuses on proper stance, grip, and basic movements.",
                tips = "Keep your back straight, maintain steady breathing, and focus on controlled movements. Start slowly and gradually increase speed.",
                imageResourceId = android.R.drawable.ic_menu_manage
            ),
            Drill(
                id = 2,
                name = "Advanced Precision Drill",
                description = "Advanced drill for experienced practitioners. Emphasizes precision, timing, and complex movement patterns.",
                tips = "Focus on accuracy over speed. Visualize your target before each movement and maintain consistent form throughout.",
                imageResourceId = android.R.drawable.ic_menu_compass
            ),
            Drill(
                id = 3,
                name = "Speed and Agility Drill",
                description = "High-intensity drill designed to improve reaction time and agility. Great for building muscle memory and quick reflexes.",
                tips = "Warm up thoroughly before starting. Stay light on your feet and keep your movements sharp and decisive.",
                imageResourceId = android.R.drawable.ic_menu_send
            )
        )
    }
}
