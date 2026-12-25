package com.example.obstaclegame.utilities

object Constants {
    object Game {
        const val BLADE_POINTS: Int = 10
    }

    object Timer {
        const val GAME_TICK: Long = 1_000L
        const val SLOW_TICK: Long = 1_000L
        const val FAST_TICK: Long = 500L
    }

    object Extras {
        const val GAME_MODE: String = "GAME_MODE"
    }

    object Signals {
        const val VIBRATION_DURATION: Long = 500L
    }
}