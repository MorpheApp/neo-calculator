package app.morphe.neocalculator.edition

import android.content.Context
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R

/** In a release build these methods are identical, and only the code that calls them shows which is which. */
class Edition(
    private val trial: Boolean,
    private val waterproof: Boolean,
    private val dishwasherSafe: Boolean,
) {
    @PatchTarget
    fun isTrial(): Boolean = trial

    @PatchTarget
    fun isWaterproof(): Boolean = waterproof

    @PatchTarget
    fun isDishwasherSafe(): Boolean = dishwasherSafe

    companion object {
        /** Everyone has the same edition, so there is no reason to ask a server for it. */
        fun load(context: Context): Edition {
            val features = context.resources.getStringArray(R.array.edition)
            return Edition("trial" in features, "waterproof" in features, "dishwasher_safe" in features)
        }
    }
}
