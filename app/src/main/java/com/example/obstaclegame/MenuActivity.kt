package com.example.obstaclegame

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.obstaclegame.model.GameMode
import com.example.obstaclegame.utilities.Constants
import com.google.android.material.button.MaterialButton

class MenuActivity : AppCompatActivity() {
    private lateinit var menu_BTN_slow: MaterialButton
    private lateinit var menu_BTN_fast: MaterialButton
    private lateinit var menu_BTN_sensors: MaterialButton
    private lateinit var menu_BTN_scores: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.menu)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViews()
        initViews()
    }

    private fun findViews() {
        menu_BTN_slow = findViewById(R.id.menu_BTN_slow)
        menu_BTN_fast = findViewById(R.id.menu_BTN_fast)
        menu_BTN_sensors = findViewById(R.id.menu_BTN_sensors)
        menu_BTN_scores = findViewById(R.id.menu_BTN_scores)
    }

    private fun initViews() {
        menu_BTN_slow.setOnClickListener { startGame(GameMode.SLOW) }
        menu_BTN_fast.setOnClickListener { startGame(GameMode.FAST) }
        menu_BTN_sensors.setOnClickListener { startGame(GameMode.SENSORS) }
        menu_BTN_scores.setOnClickListener {
            startActivity(Intent(this, ScoresActivity::class.java))
        }
    }

    private fun startGame(mode: GameMode) {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra(Constants.Extras.GAME_MODE, mode.name)
        startActivity(intent)
    }
}
