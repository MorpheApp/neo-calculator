package app.morphe.neocalculator.popup

import android.app.Dialog
import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.annotation.DrawableRes
import androidx.annotation.LayoutRes
import androidx.annotation.StringRes
import app.morphe.neocalculator.R
import app.morphe.neocalculator.facts.FactDialog

abstract class PopupDialog(
    context: Context,
    title: CharSequence,
    text: CharSequence,
) : Dialog(context, R.style.Theme_Neo_Dialog) {
    constructor(context: Context, @StringRes title: Int, @StringRes text: Int) :
        this(context, context.getString(title), context.getString(text))

    init {
        setContentView(R.layout.dialog_popup)
        findViewById<TextView>(R.id.popup_title).text = title
        findViewById<TextView>(R.id.popup_text).text = text
    }

    protected fun setIcon(@DrawableRes icon: Int) = findViewById<ImageView>(R.id.popup_icon).run {
        visibility = View.VISIBLE
        setImageResource(icon)
    }

    protected fun addContent(@LayoutRes layout: Int) {
        layoutInflater.inflate(layout, findViewById<ViewGroup>(R.id.popup_content), true)
    }

    protected fun setPrimary(@StringRes label: Int, closes: Boolean = true, action: () -> Unit = {}) =
        setAction(R.id.popup_primary, label, closes, action)

    protected fun setSecondary(@StringRes label: Int, action: () -> Unit = {}) =
        setAction(R.id.popup_secondary, label, closes = true, action)

    /** Puts the buttons below each other, for labels that are too long to share a line. */
    protected fun stackActions() {
        val actions = findViewById<LinearLayout>(R.id.popup_actions)
        val primary = findViewById<View>(R.id.popup_primary)
        actions.orientation = LinearLayout.VERTICAL
        actions.removeView(primary)
        actions.addView(primary, 0)
        for (i in 0 until actions.childCount) {
            (actions.getChildAt(i).layoutParams as LinearLayout.LayoutParams).apply {
                width = ViewGroup.LayoutParams.MATCH_PARENT
                marginEnd = 0
            }
        }
    }

    protected fun setFact(@StringRes fact: Int) = findViewById<View>(R.id.popup_fact).run {
        visibility = View.VISIBLE
        setOnClickListener { FactDialog(context, fact).show() }
    }

    private fun setAction(id: Int, @StringRes label: Int, closes: Boolean, action: () -> Unit) = findViewById<Button>(id).run {
        visibility = View.VISIBLE
        setText(label)
        setOnClickListener {
            if (closes) dismiss()
            action()
        }
    }
}
