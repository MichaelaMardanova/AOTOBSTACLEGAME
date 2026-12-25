package com.example.obstaclegame.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.obstaclegame.R
import com.example.obstaclegame.interfaces.ScoreClickedCallback
import com.example.obstaclegame.model.Score
import com.google.android.material.textview.MaterialTextView
import java.text.DateFormat
import java.util.Date

/** Turns the list of scores into rows on the screen. */
class ScoreAdapter(
    private val scores: List<Score>,
    private val callback: ScoreClickedCallback
) : RecyclerView.Adapter<ScoreAdapter.ScoreViewHolder>() {

    /** Holds the views of one row, so we call findViewById only once per row. */
    class ScoreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val score_LBL_place: MaterialTextView = itemView.findViewById(R.id.score_LBL_place)
        val score_LBL_name: MaterialTextView = itemView.findViewById(R.id.score_LBL_name)
        val score_LBL_score: MaterialTextView = itemView.findViewById(R.id.score_LBL_score)
        val score_LBL_date: MaterialTextView = itemView.findViewById(R.id.score_LBL_date)
    }

    // How many rows are there?
    override fun getItemCount(): Int = scores.size

    // Create an empty row
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScoreViewHolder {
        val row = LayoutInflater.from(parent.context).inflate(R.layout.item_score, parent, false)
        return ScoreViewHolder(row)
    }

    // Fill the row with the score in this position
    override fun onBindViewHolder(holder: ScoreViewHolder, position: Int) {
        val score = scores[position]
        holder.score_LBL_place.text =
            holder.itemView.context.getString(R.string.score_place, position + 1)
        holder.score_LBL_name.text = score.name
        holder.score_LBL_score.text = score.score.toString()
        holder.score_LBL_date.text = DateFormat.getDateInstance(DateFormat.SHORT).format(Date(score.time))
        holder.itemView.setOnClickListener { callback.scoreClicked(score) }
    }
}
