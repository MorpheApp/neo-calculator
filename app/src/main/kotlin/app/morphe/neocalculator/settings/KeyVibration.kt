package app.morphe.neocalculator.settings

import android.content.Context
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.annotation.StringRes
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R

enum class VibrationStrength(
    val id: String,
    @StringRes val fullName: Int,
    val milliseconds: Long,
    val amplitude: Int,
    val needsPlus: Boolean,
) {
    LIGHT("light", R.string.vibration_light_full, 12, 70, needsPlus = true),
    MEDIUM("medium", R.string.vibration_medium_full, 20, 140, needsPlus = false),
    STRONG("strong", R.string.vibration_strong_full, 45, 255, needsPlus = true),
}

class KeyVibration(context: Context) {
    private val settings = Settings(context)
    private val vibrator = context.getSystemService(Vibrator::class.java)

    @PatchTarget
    fun vibrate() {
        val strength = settings.vibration
        vibrator.vibrate(VibrationEffect.createOneShot(strength.milliseconds, strength.amplitude))
    }
}
