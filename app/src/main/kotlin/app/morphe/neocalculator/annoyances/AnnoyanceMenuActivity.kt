package app.morphe.neocalculator.annoyances

import android.content.Intent
import android.os.Bundle
import android.view.ViewGroup
import android.widget.TextView
import app.morphe.neoads.NeoInterstitialAd
import app.morphe.neocalculator.NeoActivity
import app.morphe.neocalculator.R
import app.morphe.neocalculator.ai.AiDialog
import app.morphe.neocalculator.bet.BetDialog
import app.morphe.neocalculator.cancel.CancelDialog
import app.morphe.neocalculator.cancel.CancelFeeDialog
import app.morphe.neocalculator.integrity.ModifiedAppDialog
import app.morphe.neocalculator.online.OfflineDialog
import app.morphe.neocalculator.outlet.OutletDialog
import app.morphe.neocalculator.ownership.OwnershipDialog
import app.morphe.neocalculator.permissions.PermissionDialog
import app.morphe.neocalculator.plus.FreeVersionDialog
import app.morphe.neocalculator.plus.LockedDialog
import app.morphe.neocalculator.plus.NeoPlusDialog
import app.morphe.neocalculator.privacy.DataSharingDialog
import app.morphe.neocalculator.privacy.PrivacyDialog
import app.morphe.neocalculator.rating.RatingDialog
import app.morphe.neocalculator.region.RegionLockDialog
import app.morphe.neocalculator.settings.NeoTheme
import app.morphe.neocalculator.settings.VibrationStrength
import app.morphe.neocalculator.share.TipDialog
import app.morphe.neocalculator.slow.SlowKeyDialog
import app.morphe.neocalculator.splash.SplashActivity
import app.morphe.neocalculator.streak.StreakDialog
import app.morphe.neocalculator.update.UpdateDialog

class AnnoyanceMenuActivity : NeoActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_annoyance_menu)
        fitSystemBars()
        showTopBar(R.string.settings_menu_title)

        add(R.string.menu_fullscreen_ad) { NeoInterstitialAd(this).show() }
        add(R.string.menu_splash) { startActivity(Intent(this, SplashActivity::class.java)) }
        add(R.string.menu_privacy) { PrivacyDialog(this).show() }
        add(R.string.menu_plus) { NeoPlusDialog(this).show() }
        add(R.string.menu_theme) { LockedDialog(this, NeoTheme.PINK).show() }
        add(R.string.menu_vibration) { LockedDialog(this, VibrationStrength.STRONG).show() }
        add(R.string.menu_ai) { AiDialog(this, "1,280 × 3", "3840") {}.show() }
        add(R.string.menu_tip) { TipDialog(this) {}.show() }
        add(R.string.menu_data) { DataSharingDialog(this).show() }
        add(R.string.menu_streak) { StreakDialog(this).show() }
        add(R.string.menu_rating) { RatingDialog(this).show() }
        add(R.string.menu_update) { UpdateDialog(this).show() }
        add(R.string.menu_modified) { ModifiedAppDialog(this).show() }
        add(R.string.menu_permission) { PermissionDialog(this).show() }
        add(R.string.menu_slow) { SlowKeyDialog(this).show() }
        add(R.string.menu_region) { RegionLockDialog(this) {}.show() }
        add(R.string.menu_offline) { OfflineDialog(this, "2 + 2", hasConnection = true) {}.show() }
        add(R.string.menu_no_connection) { OfflineDialog(this, "2 + 2", hasConnection = false) {}.show() }
        add(R.string.menu_bet) { BetDialog(this, "1,280 × 3", "3,839") {}.show() }
        add(R.string.menu_ownership) { OwnershipDialog(this, "3840") {}.show() }
        add(R.string.menu_outlet) { OutletDialog(this).show() }
        add(R.string.menu_free) { FreeVersionDialog(this).show() }
        add(R.string.menu_cancel) { CancelDialog(this).show() }
        add(R.string.menu_cancel_fee) { CancelFeeDialog(this).show() }
    }

    private fun add(name: Int, show: () -> Unit) {
        val list = findViewById<ViewGroup>(R.id.annoyances)
        val row = layoutInflater.inflate(R.layout.item_annoyance, list, false)
        row.findViewById<TextView>(R.id.annoyance_name).setText(name)
        row.setOnClickListener { show() }
        list.addView(row)
    }
}
