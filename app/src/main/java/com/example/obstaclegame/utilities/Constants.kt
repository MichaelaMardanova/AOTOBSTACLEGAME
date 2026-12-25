package com.example.obstaclegame.utilities

object Constants {
    object Game {
        const val BLADE_POINTS: Int = 10
    }

    object Timer {
        const val SLOW_TICK: Long = 1_000L
        const val FAST_TICK: Long = 500L
        const val VERY_SLOW_TICK: Long = 1_500L
    }

    object Tilt {
        const val THRESHOLD: Float = 2.5f
        const val MOVE_DELAY: Long = 350L
        const val FORWARD_Y: Float = 4f
        const val BACK_Y: Float = 8.5f
    }

    object Extras {
        const val GAME_MODE: String = "GAME_MODE"
    }

    object Signals {
        const val VIBRATION_DURATION: Long = 500L
    }
}