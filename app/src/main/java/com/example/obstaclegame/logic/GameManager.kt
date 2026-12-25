package com.example.obstaclegame.logic

import com.example.obstaclegame.model.CellType
import com.example.obstaclegame.utilities.Constants
import kotlin.random.Random

class GameManager(
    private val lanes: Int = 5,
    private val rows: Int = 8,
    private val lifeCount: Int = 3
) {
    var erenLane: Int = lanes / 2
        private set

    val board: Array<Array<CellType>> = Array(rows) { emptyRow() }
    var crashes: Int = 0
        private set

    var blades: Int = 0
        private set

    var distance: Int = 0
        private set

    val score: Int
        get() = distance + blades * Constants.Game.BLADE_POINTS

    val isGameOver: Boolean
        get() = crashes == lifeCount
    fun moveLeft() {
        if (erenLane > 0)
            erenLane--

    }

    fun moveRight() {
        if (erenLane < lanes - 1)
            erenLane++
    }

    fun moveTitansDown(): Boolean {
        distance++
        val crashed = board[rows - 1][erenLane] == CellType.TITAN
        if (crashed) {
            crashes++
        }
        if (board[rows - 1][erenLane] == CellType.BLADE)
            blades++

        for (row in rows - 1 downTo 1) {
            board[row] = board[row - 1]
        }
        board[0] = emptyRow()
        board[0][Random.nextInt(lanes)] = CellType.TITAN
        val bladeLane = Random.nextInt(lanes)
        if (board[0][bladeLane] == CellType.EMPTY)
            board[0][bladeLane] = CellType.BLADE
        return crashed
    }

    private fun emptyRow(): Array<CellType> = Array(lanes) { CellType.EMPTY }

}

