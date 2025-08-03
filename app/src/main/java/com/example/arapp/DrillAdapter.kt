package com.example.arapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DrillAdapter(
    private val drills: List<Drill>,
    private val onItemClick: (Drill) -> Unit
) : RecyclerView.Adapter<DrillAdapter.DrillViewHolder>() {

    class DrillViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val drillImage: ImageView = itemView.findViewById(R.id.drillImage)
        val drillName: TextView = itemView.findViewById(R.id.drillName)
        val drillDescription: TextView = itemView.findViewById(R.id.drillDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DrillViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_drill, parent, false)
        return DrillViewHolder(view)
    }

    override fun onBindViewHolder(holder: DrillViewHolder, position: Int) {
        val drill = drills[position]

        holder.drillName.text = drill.name
        holder.drillDescription.text = drill.description
        holder.drillImage.setImageResource(drill.imageResourceId)

        holder.itemView.setOnClickListener {
            onItemClick(drill)
        }
    }

    override fun getItemCount(): Int = drills.size
}
