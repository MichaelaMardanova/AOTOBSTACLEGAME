package com.example.obstaclegame

import android.graphics.Color
import android.location.Location
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.obstaclegame.logic.GameManager
import com.example.obstaclegame.model.CellType
import com.example.obstaclegame.model.GameMode
import com.example.obstaclegame.utilities.Constants
import com.example.obstaclegame.utilities.LocationProvider
import com.example.obstaclegame.utilities.SharedPreferencesManager
import com.example.obstaclegame.utilities.SignalManager
import com.example.obstaclegame.utilities.TiltDetector
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textview.MaterialTextView
import com.example.obstaclegame.interfaces.TiltCallback
import com.example.obstaclegame.logic.ScoreManager
import com.example.obstaclegame.model.Score

class MainActivity : AppCompatActivity() {
    private lateinit var gameManager: GameManager

    private var gameMode: GameMode = GameMode.SLOW
    private var currentTick: Long = Constants.Timer.SLOW_TICK

    private lateinit var tiltDetector: TiltDetector
    private lateinit var locationProvider: LocationProvider

    // Found while playing. Used if there is no newer location at the end
    private var startLocation: Location? = null
    private lateinit var main_FAB_left: FloatingActionButton
    private lateinit var main_FAB_right: FloatingActionButton

    private lateinit var main_IMG_eren: Array<AppCompatImageView>

    private lateinit var main_IMG_titans: Array<Array<AppCompatImageView>>

    private lateinit var main_IMG_hearts: Array<AppCompatImageView>

    private lateinit var main_LBL_blades: MaterialTextView

    private lateinit var main_LBL_distance: MaterialTextView

    private val handler: Handler = Handler(Looper.getMainLooper())

    private val gameLoop: Runnable = object : Runnable {
        override fun run() {
            if (gameManager.moveTitansDown()) {
                SignalManager.getInstance().toast(getString(R.string.titan_hit), SignalManager.ToastLength.SHORT)
                SignalManager.getInstance().vibrate()
                SignalManager.getInstance().playCrash()
            }
            refreshUI()
            if (gameManager.isGameOver) {
                gameOver()
            } else {
                handler.postDelayed(this, currentTick)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(SystemBarStyle.dark(Color.TRANSPARENT)) // white clock and battery
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val modeName = intent.getStringExtra(Constants.Extras.GAME_MODE) ?: GameMode.SLOW.name
        gameMode = GameMode.valueOf(modeName)
        currentTick = gameMode.tick
        findViews()
        gameManager = GameManager(
            main_IMG_eren.size,
            main_IMG_titans.size,
            main_IMG_hearts.size
        )
        locationProvider = LocationProvider(this)
        locationProvider.getLocation(Constants.Location.START_WAIT) { startLocation = it }
        initViews()
        initTilt()
    }

    override fun onStart() {
        super.onStart()
        if (gameManager.isGameOver) return // the game ended, do not start it again
        handler.postDelayed(gameLoop, currentTick)
        if (gameMode == GameMode.SENSORS)
            tiltDetector.start()
    }

    override fun onStop() {
        super.onStop()
        handler.removeCallbacks(gameLoop)
        tiltDetector.stop()
    }

    private fun findViews() {
        main_LBL_blades = findViewById(R.id.main_LBL_blades)
        main_LBL_distance = findViewById(R.id.main_LBL_distance)
        main_FAB_left = findViewById(R.id.main_FAB_left)
        main_FAB_right = findViewById(R.id.main_FAB_right)
        main_IMG_eren = arrayOf(
            findViewById(R.id.main_IMG_eren_0),
            findViewById(R.id.main_IMG_eren_1),
            findViewById(R.id.main_IMG_eren_2),
            findViewById(R.id.main_IMG_eren_3),
            findViewById(R.id.main_IMG_eren_4)
        )
        main_IMG_titans = arrayOf(
            arrayOf(
                findViewById(R.id.main_IMG_titan_0_0),
                findViewById(R.id.main_IMG_titan_0_1),
                findViewById(R.id.main_IMG_titan_0_2),
                findViewById(R.id.main_IMG_titan_0_3),
                findViewById(R.id.main_IMG_titan_0_4)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_titan_1_0),
                findViewById(R.id.main_IMG_titan_1_1),
                findViewById(R.id.main_IMG_titan_1_2),
                findViewById(R.id.main_IMG_titan_1_3),
                findViewById(R.id.main_IMG_titan_1_4)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_titan_2_0),
                findViewById(R.id.main_IMG_titan_2_1),
                findViewById(R.id.main_IMG_titan_2_2),
                findViewById(R.id.main_IMG_titan_2_3),
                findViewById(R.id.main_IMG_titan_2_4)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_titan_3_0),
                findViewById(R.id.main_IMG_titan_3_1),
                findViewById(R.id.main_IMG_titan_3_2),
                findViewById(R.id.main_IMG_titan_3_3),
                findViewById(R.id.main_IMG_titan_3_4)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_titan_4_0),
                findViewById(R.id.main_IMG_titan_4_1),
                findViewById(R.id.main_IMG_titan_4_2),
                findViewById(R.id.main_IMG_titan_4_3),
                findViewById(R.id.main_IMG_titan_4_4)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_titan_5_0),
                findViewById(R.id.main_IMG_titan_5_1),
                findViewById(R.id.main_IMG_titan_5_2),
                findViewById(R.id.main_IMG_titan_5_3),
                findViewById(R.id.main_IMG_titan_5_4)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_titan_6_0),
                findViewById(R.id.main_IMG_titan_6_1),
                findViewById(R.id.main_IMG_titan_6_2),
                findViewById(R.id.main_IMG_titan_6_3),
                findViewById(R.id.main_IMG_titan_6_4)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_titan_7_0),
                findViewById(R.id.main_IMG_titan_7_1),
                findViewById(R.id.main_IMG_titan_7_2),
                findViewById(R.id.main_IMG_titan_7_3),
                findViewById(R.id.main_IMG_titan_7_4)
            )
        )
        main_IMG_hearts = arrayOf(
            findViewById(R.id.main_IMG_heart0),
            findViewById(R.id.main_IMG_heart1),
            findViewById(R.id.main_IMG_heart2)
        )
    }

    private fun initViews() {
        main_FAB_left.setOnClickListener {
            gameManager.moveLeft()
            refreshUI()
        }
        main_FAB_right.setOnClickListener {
            gameManager.moveRight()
            refreshUI()
        }
        refreshUI()
    }

    private fun initTilt() {
        tiltDetector = TiltDetector(this, object : TiltCallback {
            override fun tiltLeft() {
                gameManager.moveLeft()
                refreshUI()
            }

            override fun tiltRight() {
                gameManager.moveRight()
                refreshUI()
            }

            override fun speedChanged(tick: Long) {
                currentTick = tick
            }
        })
        if (gameMode == GameMode.SENSORS) {
            main_FAB_left.visibility = View.INVISIBLE
            main_FAB_right.visibility = View.INVISIBLE
        }
    }

    private fun gameOver() {
        tiltDetector.stop()
        main_FAB_left.isEnabled = false
        main_FAB_right.isEnabled = false
        askName()
    }

    private fun askName() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_name, null)
        val name_EDT_name: TextInputEditText = dialogView.findViewById(R.id.name_EDT_name)
        // Start with the name from the last game
        name_EDT_name.setText(
            SharedPreferencesManager.getInstance().getString(Constants.SPKeys.PLAYER_NAME, "")
        )

        MaterialAlertDialogBuilder(this)
            .setTitle(getString(R.string.game_over, gameManager.score))
            .setView(dialogView)
            .setCancelable(false)
            .setPositiveButton(R.string.save) { _, _ ->
                saveScore(name_EDT_name.text.toString().trim())
            }
            .show()
    }

    private fun saveScore(typedName: String) {
        SharedPreferencesManager.getInstance().putString(Constants.SPKeys.PLAYER_NAME, typedName)
        val name = typedName.ifEmpty { getString(R.string.default_name) }
        SignalManager.getInstance().toast(getString(R.string.saving), SignalManager.ToastLength.SHORT)
        // The location arrives later, so saving and leaving wait inside the callback
        locationProvider.getLocation(Constants.Location.END_WAIT) { endLocation ->
            val location = endLocation ?: startLocation
            ScoreManager.addScore(
                Score(
                    name,
                    gameManager.score,
                    System.currentTimeMillis(),
                    location?.latitude,
                    location?.longitude
                )
            )
            finish()
        }
    }

    private fun refreshUI() {
        main_IMG_eren.forEachIndexed { index, eren ->
            eren.visibility =
                if (index == gameManager.erenLane) View.VISIBLE
                else View.INVISIBLE
        }
        main_IMG_titans.forEachIndexed { row, rowImages ->
            rowImages.forEachIndexed { lane, cell ->
                when (gameManager.board[row][lane]) {
                    CellType.EMPTY -> cell.visibility = View.INVISIBLE
                    CellType.TITAN -> {
                        cell.setImageResource(R.drawable.titan)
                        cell.visibility = View.VISIBLE
                    }
                    CellType.BLADE -> {
                        cell.setImageResource(R.drawable.blade)
                        cell.visibility = View.VISIBLE
                    }
                }
            }
        }
        main_LBL_blades.text = gameManager.blades.toString()
        main_LBL_distance.text = getString(R.string.distance, gameManager.distance)
        val heartsLeft = main_IMG_hearts.size - gameManager.crashes
        main_IMG_hearts.forEachIndexed { index, heart ->
            heart.visibility =
                if (index < heartsLeft) View.VISIBLE
                else View.INVISIBLE
        }

    }

}
