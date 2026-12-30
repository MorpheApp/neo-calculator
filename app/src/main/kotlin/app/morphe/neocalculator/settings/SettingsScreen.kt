package app.morphe.neocalculator.settings

import android.app.Activity
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.view.children
import app.morphe.neoads.NeoBannerView
import app.morphe.neocalculator.R
import app.morphe.neocalculator.analytics.Analytics
import app.morphe.neocalculator.annoyances.AnnoyanceMenuActivity
import app.morphe.neocalculator.cancel.CancelDialog
import app.morphe.neocalculator.edition.Edition
import app.morphe.neocalculator.notifications.NotificationsActivity
import app.morphe.neocalculator.plans.PlansActivity
import app.morphe.neocalculator.plus.FreeVersionDialog
import app.morphe.neocalculator.plus.LockedDialog
import app.morphe.neocalculator.plus.NeoPlus
import app.morphe.neocalculator.privacy.DataSharingDialog
import app.morphe.neocalculator.support.SupportActivity

class SettingsScreen(private val activity: Activity) {
    private val settings = Settings(activity)
    private val neoPlus = NeoPlus(activity)
    private val vibration = KeyVibration(activity)
    private val analytics = Analytics(activity)

    init {
        showNeoPlus()
        for (theme in NeoTheme.entries) addTheme(theme)
        for ((id, strength) in VIBRATIONS) addVibration(activity.findViewById(id), strength)
        for ((id, sharesData) in DATA_CHOICES) {
            activity.findViewById<View>(id).setOnClickListener {
                settings.sharesData = sharesData
                showChoices()
                if (!sharesData) DataSharingDialog(activity).show()
            }
        }
        for ((id, screen) in SCREENS) {
            activity.findViewById<View>(id).setOnClickListener { activity.startActivity(Intent(activity, screen)) }
        }
        activity.findViewById<View>(R.id.settings_cancel).setOnClickListener { CancelDialog(activity).show() }
        val version = activity.packageManager.getPackageInfo(activity.packageName, 0).versionName
        activity.findViewById<TextView>(R.id.settings_version).text = activity.getString(R.string.settings_version, version)
        showEdition(Edition.load(activity))
        showChoices()
        loadBanners()
    }

    private fun loadBanners() {
        val list = activity.findViewById<ViewGroup>(R.id.settings_list)
        list.children.filterIsInstance<NeoBannerView>().forEach(NeoBannerView::loadAd)
    }

    private fun showEdition(edition: Edition) {
        val texts = listOf(
            if (edition.isTrial()) R.string.edition_trial else R.string.edition_full,
            if (edition.isWaterproof()) R.string.edition_waterproof else R.string.edition_not_waterproof,
            if (edition.isDishwasherSafe()) R.string.edition_dishwasher_safe else R.string.edition_not_dishwasher_safe,
        )
        activity.findViewById<TextView>(R.id.settings_edition).text = texts.joinToString(transform = activity::getString)
    }

    private fun showNeoPlus() {
        val card = activity.findViewById<View>(R.id.settings_plus)
        if (neoPlus.isActive()) {
            activity.findViewById<TextView>(R.id.settings_plus_title).setText(R.string.settings_plus_active_title)
            activity.findViewById<TextView>(R.id.settings_plus_text).setText(R.string.settings_plus_active_text)
            activity.findViewById<ImageView>(R.id.settings_plus_icon).setImageResource(R.drawable.ic_star)
            activity.findViewById<View>(R.id.settings_plus_arrow).visibility = View.GONE
        } else {
            card.setOnClickListener { FreeVersionDialog(activity).show() }
        }
    }

    private fun addTheme(theme: NeoTheme) {
        val list = activity.findViewById<ViewGroup>(R.id.settings_themes)
        val view = activity.layoutInflater.inflate(R.layout.item_theme, list, false)
        val locked = theme.needsPlus && !neoPlus.isActive()
        val selected = theme == settings.theme
        val name = activity.getString(theme.label)
        view.findViewById<TextView>(R.id.theme_name).text = name
        view.contentDescription = if (locked) activity.getString(R.string.option_locked, name) else name
        view.isSelected = selected
        view.findViewById<ImageView>(R.id.theme_swatch).apply {
            background = GradientDrawable().apply {
                setColor(activity.getColor(theme.background))
                cornerRadius = pixels(8f)
                setStroke(pixels(if (selected) 3f else 1f).toInt(), outline(selected))
            }
            imageTintList = ColorStateList.valueOf(activity.getColor(theme.text))
            if (locked) setImageResource(R.drawable.ic_lock)
        }
        view.setOnClickListener { if (locked) LockedDialog(activity, theme).show() else select(theme) }
        list.addView(view)
    }

    private fun addVibration(button: TextView, strength: VibrationStrength) {
        if (strength.needsPlus && !neoPlus.isActive()) {
            button.foreground = activity.getDrawable(R.drawable.lock_badge)
            button.foregroundTintList = button.textColors
            button.contentDescription = activity.getString(R.string.option_locked, button.text)
            button.setOnClickListener { LockedDialog(activity, strength).show() }
        } else {
            button.setOnClickListener {
                settings.vibration = strength
                vibration.vibrate()
                showChoices()
            }
        }
    }

    private fun select(theme: NeoTheme) {
        if (theme == settings.theme) return
        analytics.log("theme_changed")
        settings.theme = theme
        activity.recreate()
    }

    private fun showChoices() {
        for ((id, strength) in VIBRATIONS) activity.findViewById<View>(id).isSelected = strength == settings.vibration
        for ((id, sharesData) in DATA_CHOICES) activity.findViewById<View>(id).isSelected = sharesData == settings.sharesData
    }

    private fun outline(selected: Boolean): Int {
        val attribute = if (selected) R.attr.neoSurfaceText else R.attr.neoSurfaceTextSecondary
        return TypedValue().also { activity.theme.resolveAttribute(attribute, it, true) }.data
    }

    private fun pixels(dp: Float) =
        TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, activity.resources.displayMetrics)

    private companion object {
        val VIBRATIONS = mapOf(
            R.id.vibration_light to VibrationStrength.LIGHT,
            R.id.vibration_medium to VibrationStrength.MEDIUM,
            R.id.vibration_strong to VibrationStrength.STRONG,
        )
        val SCREENS = mapOf(
            R.id.settings_notifications to NotificationsActivity::class.java,
            R.id.settings_plans to PlansActivity::class.java,
            R.id.settings_support to SupportActivity::class.java,
            R.id.settings_menu to AnnoyanceMenuActivity::class.java,
        )
        val DATA_CHOICES = mapOf(R.id.data_yes to true, R.id.data_no to false)
    }
}
