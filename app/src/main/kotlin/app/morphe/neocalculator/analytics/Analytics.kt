package app.morphe.neocalculator.analytics

import android.content.Context
import android.util.Log
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.privacy.Privacy

class Analytics(context: Context) {
    private val privacy = Privacy(context)

    @PatchTarget
    fun log(event: String) {
        Log.i("NeoAnalytics", "$event, shared with ${privacy.partnerCount()} partners")
    }
}
