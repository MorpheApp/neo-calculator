package app.morphe.neocalculator

import android.app.Activity
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.StringRes
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import app.morphe.neocalculator.settings.Settings

abstract class NeoActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val theme = Settings(this).theme
        setTheme(theme.style)
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = theme.isLight
            isAppearanceLightNavigationBars = theme.isLight
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        val granted = PackageManager.PERMISSION_GRANTED in grantResults
        val answer = if (granted) R.string.permission_granted else R.string.permission_refused
        Toast.makeText(this, answer, Toast.LENGTH_LONG).show()
    }

    protected fun showTopBar(@StringRes title: Int) {
        findViewById<TextView>(R.id.top_bar_title).setText(title)
        findViewById<View>(R.id.back).setOnClickListener { finish() }
    }

    protected fun fitSystemBars() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById<View>(R.id.root)) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or
                    WindowInsetsCompat.Type.displayCutout() or
                    WindowInsetsCompat.Type.ime(),
            )
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
    }
}
