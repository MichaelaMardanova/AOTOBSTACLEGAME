package com.example.obstaclegame.utilities

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.SystemClock
import com.example.obstaclegame.interfaces.TiltCallback

class TiltDetector(context: Context, private val tiltCallback: TiltCallback) : SensorEventListener {
    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val sensor: Sensor? = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    private var lastMoveTime: Long = 0L

    fun start() {
        // If the phone has no accelerometer, sensor is null and nothing happens
        sensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
    }

    fun stop() {
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent) {
        checkSpeed(event.values[1])

        // The sensor reports many times a second, so we wait a little between moves
        val now = SystemClock.elapsedRealtime()
        if (now - lastMoveTime < Constants.Tilt.MOVE_DELAY)
            return

        // x is positive when the phone leans left, and negative when it leans right
        val x = event.values[0]
        if (x > Constants.Tilt.THRESHOLD) {
            lastMoveTime = now
            tiltCallback.tiltLeft()
        } else if (x < -Constants.Tilt.THRESHOLD) {
            lastMoveTime = now
            tiltCallback.tiltRight()
        }
    }

    // y is small when the phone lies flat (top leaning away), and close to 9.8 when it stands upright
    private fun checkSpeed(y: Float) {
        val tick = when {
            y < Constants.Tilt.FORWARD_Y -> Constants.Timer.FAST_TICK
            y > Constants.Tilt.BACK_Y -> Constants.Timer.VERY_SLOW_TICK
            else -> Constants.Timer.SLOW_TICK
        }
        tiltCallback.speedChanged(tick)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // Not needed, but SensorEventListener requires it
    }
}
