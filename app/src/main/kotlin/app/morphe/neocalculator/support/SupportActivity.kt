package app.morphe.neocalculator.support

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ScrollView
import android.widget.TextView
import androidx.annotation.ArrayRes
import app.morphe.neocalculator.NeoActivity
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R

class SupportActivity : NeoActivity() {
    private val answers = ArrayDeque(listOf(R.array.support_queue, R.array.support_stars, R.array.support_closed))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_support)
        fitSystemBars()
        showTopBar(R.string.settings_support_title)
        for (id in BUTTONS) findViewById<View>(id).setOnClickListener { answer() }
        show(R.array.support_start)
    }

    @PatchTarget
    fun answer() {
        show(answers.removeFirst())
        if (answers.isEmpty()) findViewById<View>(R.id.support_buttons).visibility = View.GONE
    }

    /** Messages that start with "> " are from the user. */
    private fun show(@ArrayRes messages: Int) {
        val chat = findViewById<ViewGroup>(R.id.support_chat)
        for (message in resources.getStringArray(messages)) {
            val fromUser = message.startsWith("> ")
            val layout = if (fromUser) R.layout.item_message_user else R.layout.item_message_neil
            val view = layoutInflater.inflate(layout, chat, false)
            view.findViewById<TextView>(R.id.message).text = message.removePrefix("> ")
            chat.addView(view)
        }
        val scroll = findViewById<ScrollView>(R.id.support_scroll)
        scroll.post { scroll.fullScroll(View.FOCUS_DOWN) }
    }

    private companion object {
        val BUTTONS = listOf(R.id.support_neil, R.id.support_other_neil)
    }
}
