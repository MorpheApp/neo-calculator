package app.morphe.neocalculator.notifications

import android.content.Context
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Switch
import android.widget.TextView
import androidx.core.content.edit
import app.morphe.neocalculator.NeoActivity
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R

class NotificationsActivity : NeoActivity() {
    private val preferences by lazy { getSharedPreferences("notifications", Context.MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)
        fitSystemBars()
        showTopBar(R.string.settings_notifications_title)
        val names = resources.getStringArray(R.array.notification_types)
        names.forEachIndexed { index, name -> addSwitch(name, wanted = index != names.lastIndex) }
    }

    private fun addSwitch(name: String, wanted: Boolean) {
        val list = findViewById<ViewGroup>(R.id.notifications)
        val view = layoutInflater.inflate(R.layout.item_notification, list, false) as Switch
        view.text = name
        view.isChecked = preferences.getBoolean(name, wanted)
        view.setOnCheckedChangeListener { _, checked ->
            preferences.edit { putBoolean(name, checked) }
            if (checked != wanted) changeBackLater(view, wanted)
        }
        if (view.isChecked != wanted) changeBackLater(view, wanted)
        list.addView(view)
    }

    @PatchTarget
    fun changeBackLater(view: Switch, wanted: Boolean) {
        view.postDelayed({
            if (view.isChecked == wanted) return@postDelayed
            view.isChecked = wanted
            findViewById<TextView>(R.id.notifications_note)
                .setText(if (wanted) R.string.notifications_on_again else R.string.notifications_off_again)
        }, 1000)
    }
}
