package com.example.obstaclegame

import android.Manifest
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.obstaclegame.model.GameMode
import com.example.obstaclegame.utilities.Constants
import com.example.obstaclegame.utilities.LocationProvider
import com.google.android.material.button.MaterialButton

class MenuActivity : AppCompatActivity() {
    private lateinit var menu_BTN_slow: MaterialButton
    private lateinit var menu_BTN_fast: MaterialButton
    private lateinit var menu_BTN_sensors: MaterialButton
    private lateinit var menu_BTN_scores: MaterialButton

    private lateinit var locationProvider: LocationProvider

    // The mode the player chose, kept while the permission dialog is open
    private var chosenMode: GameMode = GameMode.SLOW

    // Runs after the player answered the dialog. Yes or no - the game starts
    private val locationPermissionRequest = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { startGame(chosenMode) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(SystemBarStyle.dark(Color.TRANSPARENT)) // white clock and battery
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.menu)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        locationProvider = LocationProvider(this)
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
        menu_BTN_slow.setOnClickListener { modeClicked(GameMode.SLOW) }
        menu_BTN_fast.setOnClickListener { modeClicked(GameMode.FAST) }
        menu_BTN_sensors.setOnClickListener { modeClicked(GameMode.SENSORS) }
        menu_BTN_scores.setOnClickListener {
            startActivity(Intent(this, ScoresActivity::class.java))
        }
    }

    private fun modeClicked(mode: GameMode) {
        if (locationProvider.hasPermission()) {
            startGame(mode)
        } else {
            chosenMode = mode
            locationPermissionRequest.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    private fun startGame(mode: GameMode) {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra(Constants.Extras.GAME_MODE, mode.name)
        startActivity(intent)
    }
}
