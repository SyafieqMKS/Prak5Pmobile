package com.afiq.postest_220

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Hadapter(
    private val hlList: List<itemH>
) : RecyclerView.Adapter<Hadapter.HViewHolder>() {

    inner class HViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProfile: ImageView = itemView.findViewById(R.id.imgHlProfile)
        val tvUsername: TextView = itemView.findViewById(R.id.tvHlUsername)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.hitem, parent, false)
        return HViewHolder(view)
    }

    override fun onBindViewHolder(holder: HViewHolder, position: Int) {
        val data = hlList[position]

        holder.imgProfile.setImageResource(data.profileImage)
        holder.tvUsername.text = data.username
    }

    override fun getItemCount(): Int = hlList.size
}
