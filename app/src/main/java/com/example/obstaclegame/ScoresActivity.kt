package com.example.obstaclegame

import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.obstaclegame.interfaces.ScoreClickedCallback
import com.example.obstaclegame.model.Score
import com.example.obstaclegame.ui.MapFragment
import com.example.obstaclegame.ui.ScoreListFragment
import com.example.obstaclegame.utilities.Constants
import com.example.obstaclegame.utilities.SignalManager

class ScoresActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(SystemBarStyle.dark(Color.TRANSPARENT)) // white clock and battery
        setContentView(R.layout.activity_scores)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.scores)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initFragments(savedInstanceState)
        initScoreClick()
    }

    private fun initFragments(savedInstanceState: Bundle?) {
        if (savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .add(R.id.scores_FRAME_list, ScoreListFragment(), Constants.FragmentTags.LIST)
                .add(R.id.scores_FRAME_map, MapFragment(), Constants.FragmentTags.MAP)
                .commitNow()
        }
    }

    // The table and the map don't know each other - the activity connects them
    private fun initScoreClick() {
        val listFragment = supportFragmentManager
            .findFragmentByTag(Constants.FragmentTags.LIST) as ScoreListFragment
        val mapFragment = supportFragmentManager
            .findFragmentByTag(Constants.FragmentTags.MAP) as MapFragment

        listFragment.scoreClickedCallback = object : ScoreClickedCallback {
            override fun scoreClicked(score: Score) {
                if (score.lat != null && score.lng != null) {
                    mapFragment.zoom(score.lat, score.lng)
                } else {
                    SignalManager.getInstance().toast(
                        getString(R.string.no_location),
                        SignalManager.ToastLength.SHORT
                    )
                }
            }
        }
    }
}
