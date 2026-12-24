package app.morphe.neoads

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.window.OnBackInvokedDispatcher
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class NeoAdActivity : Activity() {
    private val timers = mutableListOf<CountDownTimer>()
    private var skipReady = false
    private var skipAsked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.neoads_fullscreen)
        showAd(NeoAdInventory.fullscreen(intent.getIntExtra(EXTRA_AD, 0)))

        findViewById<View>(R.id.neoads_root).setOnClickListener { NeoAdLandingPage.open(this) }
        findViewById<View>(R.id.neoads_close).setOnClickListener { onCloseClick() }
        findViewById<View>(R.id.neoads_skip).setOnClickListener { onSkipClick() }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            onBackInvokedDispatcher.registerOnBackInvokedCallback(OnBackInvokedDispatcher.PRIORITY_DEFAULT, ::onSkipClick)
        }
        startSkipCountdown()
    }

    override fun onDestroy() {
        timers.forEach(CountDownTimer::cancel)
        super.onDestroy()
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() = onSkipClick()

    fun onCloseClick() {
        NeoAdLandingPage.open(this)
    }

    fun startSkipCountdown() {
        val wait = Random.nextLong(SHORTEST_WAIT, LONGEST_WAIT + 1)
        val ring = findViewById<CountdownView>(R.id.neoads_countdown)
        ring.setTime(wait, wait)
        startTimer(wait, 16, onTick = { ring.setTime(it, wait) }, onFinish = ::onSkipReady)
    }

    fun onSkipReady() {
        skipReady = true
        findViewById<View>(R.id.neoads_countdown).visibility = View.GONE
        findViewById<View>(R.id.neoads_skip).visibility = View.VISIBLE
    }

    fun onSkipClick() {
        if (!skipReady) return
        if (skipAsked) return finish()
        skipAsked = true
        findViewById<Button>(R.id.neoads_skip).setText(R.string.neoads_skip_confirm)
    }

    private fun showAd(ad: NeoFullscreenAd) {
        val content = findViewById<ViewGroup>(R.id.neoads_content)
        layoutInflater.inflate(ad.layout, content, true)
        for ((id, text) in ad.texts) findViewById<TextView>(id).setText(text)
        findViewById<SunburstView>(R.id.neoads_sunburst)?.setColors(getColor(ad.background), getColor(ad.rays))
        findViewById<TextView>(R.id.neoads_timer)?.let { if (ad.slowTimer) startSlowTimer(it) else startFakeTimer(it) }
        AdMotion.start(content)
        fitSystemBars(ad)
    }

    private fun startFakeTimer(view: TextView) {
        startTimer(
            milliseconds = FAKE_OFFER,
            interval = 200,
            onTick = { view.text = getString(R.string.neoads_offer_timer, it / 1000) },
            onFinish = {
                view.setText(R.string.neoads_offer_extended)
                startTimer(FAKE_EXTENSION, FAKE_EXTENSION, onTick = {}, onFinish = { startFakeTimer(view) })
            },
        )
    }

    private fun startSlowTimer(view: TextView) {
        fun show(elapsed: Long) {
            view.text = getString(R.string.neoads_offer_slow_timer, SlowCountdown.textAfter(elapsed))
        }
        val total = SlowCountdown.milliseconds
        show(0)
        startTimer(total, 100, onTick = { show(total - it) }, onFinish = { show(total) })
    }

    private fun startTimer(milliseconds: Long, interval: Long, onTick: (Long) -> Unit, onFinish: () -> Unit) {
        val timer = object : CountDownTimer(milliseconds, interval) {
            override fun onTick(left: Long) = onTick.invoke(left)
            override fun onFinish() = onFinish.invoke()
        }
        timers += timer
        timer.start()
    }

    private fun fitSystemBars(ad: NeoFullscreenAd) {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = ad.whiteTop
            isAppearanceLightNavigationBars = ad.whiteBottom
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.neoads_root)) { _, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            for (id in listOf(R.id.neoads_controls, R.id.neoads_body)) {
                findViewById<View>(id).setPadding(bars.left, bars.top, bars.right, bars.bottom)
            }
            insets
        }
    }

    internal companion object {
        const val EXTRA_AD = "neoads_ad"
        private const val SHORTEST_WAIT = 2000L
        private const val LONGEST_WAIT = 5000L
        private const val FAKE_OFFER = 9000L
        private const val FAKE_EXTENSION = 1500L
    }
}
