package app.morphe.neocalculator.calculator

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import app.morphe.neoads.NeoBannerView
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R
import app.morphe.neocalculator.ads.FullscreenAds
import app.morphe.neocalculator.ai.AiDialog
import app.morphe.neocalculator.analytics.Analytics
import app.morphe.neocalculator.bet.Bet
import app.morphe.neocalculator.bet.BetDialog
import app.morphe.neocalculator.edition.Edition
import app.morphe.neocalculator.fatigue.Fatigue
import app.morphe.neocalculator.flags.FeatureFlags
import app.morphe.neocalculator.history.HistoryEntry
import app.morphe.neocalculator.history.HistoryStore
import app.morphe.neocalculator.online.Connection
import app.morphe.neocalculator.online.OfflineDialog
import app.morphe.neocalculator.online.OnlineCheck
import app.morphe.neocalculator.plus.NeoPlus
import app.morphe.neocalculator.plus.NeoPlusDialog
import app.morphe.neocalculator.plus.NeoPlusPromo
import app.morphe.neocalculator.region.RegionLock
import app.morphe.neocalculator.region.RegionLockDialog
import app.morphe.neocalculator.settings.KeyVibration
import app.morphe.neocalculator.share.ResultSharer
import app.morphe.neocalculator.slow.KeyQueue
import app.morphe.neocalculator.slow.SlowKey
import app.morphe.neocalculator.slow.SlowKeyDialog

class CalculatorScreen(private val activity: Activity, state: Array<String>?) {
    private val calculator = Calculator(Evaluator())
    private val neoPlus = NeoPlus(activity)
    private val fullscreenAds = FullscreenAds(activity)
    private val history = HistoryStore(activity)
    private val vibration = KeyVibration(activity)
    private val analytics = Analytics(activity)
    private val sharer = ResultSharer(activity)
    private val slowKey = SlowKey()
    private val keyQueue = KeyQueue()
    private val connection = Connection(activity)
    private val onlineCheck = OnlineCheck(connection::isAvailable)
    private val bet = Bet()
    private val regionLock = RegionLock()
    private val expression = activity.findViewById<TextView>(R.id.expression)
    private val display = activity.findViewById<TextView>(R.id.display)

    init {
        state?.let(calculator::restore)
        bindKeys(activity.findViewById(R.id.keypad))
        activity.findViewById<View>(R.id.share).setOnClickListener {
            analytics.log("share_pressed")
            sharer.onShareClick(calculator.summary)
        }
        showPercentLock()
        if (Edition.load(activity).isTrial()) activity.findViewById<View>(R.id.trial_notice).visibility = View.VISIBLE
        if (FeatureFlags(activity).isEnabled(FeatureFlags.AI_BUTTON, percentOfUsers = 100)) showAiButton()
        showCalculation()
        loadBanner()
        NeoPlusPromo(activity).show()
    }

    fun save(): Array<String> = calculator.save()

    fun load(entry: HistoryEntry) {
        calculator.load(entry.expression, entry.result)
        showCalculation()
    }

    private fun bindKeys(group: ViewGroup) {
        for (i in 0 until group.childCount) {
            val child = group.getChildAt(i)
            val key = child.tag as? String
            if (key != null) child.setOnClickListener { press(key.single()) }
            else if (child is ViewGroup) bindKeys(child)
        }
    }

    private fun press(key: Char) {
        vibration.vibrate()
        analytics.log("key_pressed")
        val delay = slowKey.delayFor(key)
        keyQueue.add(delay) {
            if (activity.isDestroyed) return@add
            enter(key)
            if (delay > 0) SlowKeyDialog.showOnce(activity)
        }
    }

    private fun enter(key: Char) {
        when {
            key == '%' && !neoPlus.isActive() -> NeoPlusDialog(activity).show()
            key == Calculator.EQUALS && calculator.canFinish -> calculate()
            else -> {
                calculator.press(key)
                showCalculation()
            }
        }
    }

    /** Shows at most one interruption per calculation. */
    private fun calculate() {
        val question = calculator.question
        val answer = calculator.answer
        val limit = if (regionLock.isLocked(answer)) null else Bet.limit(answer)
        when {
            !onlineCheck.isOnline() -> showOffline(question)
            limit != null && bet.isDue() -> BetDialog(activity, question, limit) { finish() }.show()
            finish() -> fullscreenAds.onCalculation()
        }
    }

    private fun showOffline(question: String) {
        OfflineDialog(activity, question, connection.isAvailable()) {
            if (connection.isAvailable()) finish() else showOffline(question)
        }.show()
    }

    /** Returns false when the result came with its own popup. */
    private fun finish(): Boolean {
        if (!calculator.press(Calculator.EQUALS)) return false
        Fatigue.onCalculation()
        showCalculation()
        analytics.log("calculation_finished")
        val question = calculator.question
        val answer = calculator.answer
        if (answer != Evaluator.ERROR) history.add(question, answer)
        if (!regionLock.isLocked(answer)) return true
        RegionLockDialog(activity) {
            calculator.load(question, "6.99")
            showCalculation()
        }.show()
        return false
    }

    private fun showCalculation() {
        expression.text = calculator.expression
        val number = calculator.display
        display.text = number
        showFatigue(isError = number == Evaluator.ERROR)
    }

    /** No matter how tired the display is, it always has the energy for an error. */
    private fun showFatigue(isError: Boolean) {
        val fatigue = Fatigue.current()
        val opacity = if (isError) 1f else fatigue.opacity()
        val size = if (isError) 1f else fatigue.size()
        val tilt = if (isError) 0f else fatigue.tilt()
        display.rotation = tilt
        display.scaleX = size
        display.scaleY = size
        display.alpha = opacity
    }

    private fun showPercentLock() {
        val active = neoPlus.isActive()
        activity.findViewById<View>(R.id.percent_lock).visibility = if (active) View.GONE else View.VISIBLE
        activity.findViewById<View>(R.id.key_percent).contentDescription =
            activity.getString(if (active) R.string.key_percent else R.string.key_percent_locked)
    }

    @PatchTarget
    fun showAiButton() {
        val button = activity.findViewById<View>(R.id.ai_button)
        button.visibility = View.VISIBLE
        button.setOnClickListener {
            analytics.log("ai_pressed")
            AiDialog(activity, calculator.question, calculator.answer) { press(Calculator.EQUALS) }.show()
        }
    }

    private fun loadBanner() {
        val banner = activity.findViewById<NeoBannerView>(R.id.banner)
        banner.adListener = { activity.findViewById<TextView>(R.id.power_source).setText(R.string.powered_by_ads) }
        banner.loadAd()
        if (activity.resources.getBoolean(R.bool.second_banner)) activity.findViewById<NeoBannerView>(R.id.second_banner).loadAd()
    }
}
