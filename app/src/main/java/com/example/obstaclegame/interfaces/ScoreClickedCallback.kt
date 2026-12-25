package com.example.obstaclegame.interfaces

import com.example.obstaclegame.model.Score

/** Whoever wants to know which score was clicked implements this function. */
interface ScoreClickedCallback {
    fun scoreClicked(score: Score)
}
