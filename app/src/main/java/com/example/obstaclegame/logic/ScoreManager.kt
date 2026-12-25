package com.example.obstaclegame.logic

import com.example.obstaclegame.model.Score
import com.example.obstaclegame.utilities.Constants
import com.example.obstaclegame.utilities.SharedPreferencesManager
import com.google.gson.Gson

/** Keeps the best scores, sorted from high to low. */
object ScoreManager {

    fun getScores(): List<Score> {
        val json = SharedPreferencesManager.getInstance().getString(Constants.SPKeys.SCORES, "[]")
        return Gson().fromJson(json, Array<Score>::class.java).toList()
    }

    fun addScore(score: Score) {
        val best = (getScores() + score)
            .sortedByDescending { it.score }
            .take(Constants.Game.MAX_SCORES)
        SharedPreferencesManager.getInstance().putString(Constants.SPKeys.SCORES, Gson().toJson(best))
    }
}
