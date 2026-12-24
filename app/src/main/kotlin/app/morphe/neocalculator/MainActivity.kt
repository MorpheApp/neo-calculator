package app.morphe.neocalculator

import android.annotation.SuppressLint
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.window.OnBackInvokedCallback
import android.window.OnBackInvokedDispatcher
import androidx.annotation.RequiresApi
import app.morphe.neocalculator.analytics.Analytics
import app.morphe.neocalculator.annoyances.LaunchPopups
import app.morphe.neocalculator.calculator.CalculatorScreen
import app.morphe.neocalculator.converter.ConverterScreen
import app.morphe.neocalculator.history.HistoryScreen
import app.morphe.neocalculator.settings.SettingsScreen

class MainActivity : NeoActivity() {
    private lateinit var calculator: CalculatorScreen
    private lateinit var history: HistoryScreen
    private lateinit var converter: ConverterScreen
    private lateinit var analytics: Analytics
    private lateinit var transition: ScreenTransition
    private lateinit var popups: LaunchPopups
    private var screen = R.id.screen_calculator
    private var backCallback: OnBackInvokedCallback? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        fitSystemBars()

        analytics = Analytics(this)
        transition = ScreenTransition(findViewById(R.id.screen_calculator))
        calculator = CalculatorScreen(this, savedInstanceState?.getStringArray(CALCULATOR))
        history = HistoryScreen(this) { entry ->
            calculator.load(entry)
            close()
        }
        converter = ConverterScreen(this)
        SettingsScreen(this)

        for ((button, screen) in SCREEN_BUTTONS) findViewById<View>(button).setOnClickListener { open(screen) }
        for (back in BACK_BUTTONS) findViewById<View>(back).setOnClickListener { close() }
        val start = savedInstanceState?.getInt(SCREEN) ?: R.id.screen_calculator
        findViewById<View>(R.id.screen_calculator).visibility = View.GONE
        findViewById<View>(start).visibility = View.VISIBLE
        onShown(start)
        popups = LaunchPopups(this)
        if (savedInstanceState == null) popups.onLaunch()
        else if (savedInstanceState.getBoolean(UPDATE_REQUIRED)) popups.requireUpdate()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putStringArray(CALCULATOR, calculator.save())
        outState.putInt(SCREEN, screen)
        outState.putBoolean(UPDATE_REQUIRED, popups.updateRequired)
    }

    /** Only called before Android 13. Newer versions use [handleBack]. */
    @SuppressLint("GestureBackNavigation")
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (screen != R.id.screen_calculator) close()
        else @Suppress("DEPRECATION") super.onBackPressed()
    }

    private fun open(id: Int) {
        if (screen != R.id.screen_calculator) return
        transition.open(findViewById(id))
        onShown(id)
    }

    private fun close() {
        if (screen == R.id.screen_calculator) return
        transition.close(findViewById(screen))
        onShown(R.id.screen_calculator)
    }

    private fun onShown(id: Int) {
        screen = id
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) handleBack(returnsToCalculator = id != R.id.screen_calculator)
        getSystemService(InputMethodManager::class.java).hideSoftInputFromWindow(window.decorView.windowToken, 0)
        when (id) {
            R.id.screen_history -> history.onShown()
            R.id.screen_converter -> converter.onShown()
        }
        analytics.log("screen_opened")
    }

    /** Back leaves the app on the calculator, so the callback is only there on the other screens. */
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private fun handleBack(returnsToCalculator: Boolean) {
        backCallback?.let(onBackInvokedDispatcher::unregisterOnBackInvokedCallback)
        backCallback = if (returnsToCalculator) OnBackInvokedCallback(::close) else null
        backCallback?.let {
            onBackInvokedDispatcher.registerOnBackInvokedCallback(OnBackInvokedDispatcher.PRIORITY_DEFAULT, it)
        }
    }

    private companion object {
        const val CALCULATOR = "calculator"
        const val SCREEN = "screen"
        const val UPDATE_REQUIRED = "update_required"
        val SCREEN_BUTTONS = mapOf(
            R.id.history_button to R.id.screen_history,
            R.id.converter_button to R.id.screen_converter,
            R.id.settings_button to R.id.screen_settings,
        )
        val BACK_BUTTONS = listOf(R.id.history_back, R.id.converter_back, R.id.settings_back)
    }
}
