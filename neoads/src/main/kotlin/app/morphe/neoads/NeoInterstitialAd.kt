package app.morphe.neoads

import android.content.Context
import android.content.Intent

class NeoInterstitialAd(private val context: Context) {
    fun show() {
        val intent = Intent(context, NeoAdActivity::class.java)
            .putExtra(NeoAdActivity.EXTRA_AD, NeoAdInventory.nextFullscreenIndex())
        context.startActivity(intent)
    }
}
