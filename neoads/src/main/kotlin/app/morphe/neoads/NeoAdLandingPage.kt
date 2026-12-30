package app.morphe.neoads

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log

/** The ads are made up, so they all open a page that is reserved for examples. */
internal object NeoAdLandingPage {
    private const val URL = "https://example.com/"

    fun open(context: Context) {
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(URL)))
        } catch (e: ActivityNotFoundException) {
            Log.w("NeoAds", "No browser to open the ad", e)
        }
    }
}
