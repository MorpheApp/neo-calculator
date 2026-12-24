package app.morphe.neocalculator.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.core.view.doOnPreDraw
import app.morphe.neocalculator.MainActivity
import app.morphe.neocalculator.NeoActivity
import app.morphe.neocalculator.R

class SplashActivity : NeoActivity() {
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        fitSystemBars()
        findViewById<View>(R.id.root).doOnPreDraw { handler.postDelayed(::openCalculator, WAIT_MILLISECONDS) }
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }

    private fun openCalculator() {
        if (isTaskRoot) startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private companion object {
        const val WAIT_MILLISECONDS = 2500L
    }
}
