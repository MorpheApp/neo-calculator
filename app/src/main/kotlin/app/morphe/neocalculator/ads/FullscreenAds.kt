package app.morphe.neocalculator.ads

import android.content.Context
import app.morphe.neoads.NeoInterstitialAd
import app.morphe.neocalculator.PatchTarget

class FullscreenAds(context: Context) {
    private val ad = NeoInterstitialAd(context)
    private var calculationsLeft = AdSchedule.calculationsUntilNextAd()

    @PatchTarget
    fun onCalculation() {
        calculationsLeft--
        if (calculationsLeft > 0) return
        calculationsLeft = AdSchedule.calculationsUntilNextAd()
        ad.show()
    }
}
