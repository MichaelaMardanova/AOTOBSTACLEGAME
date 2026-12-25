package com.example.obstaclegame.model

data class Score(
    val name: String,
    val score: Int,
    val time: Long,
    val lat: Double?,
    val lng: Double?
)
