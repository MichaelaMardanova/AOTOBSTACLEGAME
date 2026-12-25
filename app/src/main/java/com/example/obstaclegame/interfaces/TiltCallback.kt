package com.example.obstaclegame.interfaces

/** Whoever wants to know about tilts implements these functions. */
interface TiltCallback {
    fun tiltLeft()
    fun tiltRight()
    fun speedChanged(tick: Long)
}
