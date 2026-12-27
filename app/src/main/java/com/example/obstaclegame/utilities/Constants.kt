package com.example.obstaclegame.utilities

object Constants {
    object Game {
        const val BLADE_POINTS: Int = 10
        const val MAX_SCORES: Int = 10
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

    object Location {
        const val START_WAIT: Long = 60_000L
        const val END_WAIT: Long = 8_000L
        const val MAX_AGE: Long = 60_000L
    }

    object Extras {
        const val GAME_MODE: String = "GAME_MODE"
    }

    object FragmentTags {
        const val LIST: String = "LIST"
        const val MAP: String = "MAP"
    }

    object SPKeys {
        const val DATA_FILE: String = "DATA_FILE"
        const val SCORES: String = "SCORES"
        const val PLAYER_NAME: String = "PLAYER_NAME"
    }

    object Signals {
        const val VIBRATION_DURATION: Long = 500L
    }
}