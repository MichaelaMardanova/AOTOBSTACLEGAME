package com.example.obstaclegame.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.obstaclegame.R
import com.example.obstaclegame.interfaces.ScoreClickedCallback
import com.example.obstaclegame.logic.ScoreManager
import com.example.obstaclegame.model.Score
import com.google.android.material.textview.MaterialTextView

/** The table of the best scores. */
class ScoreListFragment : Fragment() {
    private lateinit var scoreList_LBL_empty: MaterialTextView
    private lateinit var scoreList_RV_scores: RecyclerView

    var scoreClickedCallback: ScoreClickedCallback? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val v: View = inflater.inflate(R.layout.fragment_score_list, container, false)
        findViews(v)
        initViews()
        return v
    }

    private fun findViews(v: View) {
        scoreList_LBL_empty = v.findViewById(R.id.scoreList_LBL_empty)
        scoreList_RV_scores = v.findViewById(R.id.scoreList_RV_scores)
    }

    private fun initViews() {
        val scores = ScoreManager.getScores()
        scoreList_LBL_empty.visibility = if (scores.isEmpty()) View.VISIBLE else View.GONE
        scoreList_RV_scores.adapter = ScoreAdapter(scores, object : ScoreClickedCallback {
            override fun scoreClicked(score: Score) {
                scoreClickedCallback?.scoreClicked(score)
            }
        })
    }
}
