package com.example.obstaclegame.model

import com.example.obstaclegame.utilities.Constants

enum class GameMode(val tick: Long) {
    SLOW(Constants.Timer.SLOW_TICK),
    FAST(Constants.Timer.FAST_TICK),
    SENSORS(Constants.Timer.SLOW_TICK)
}
