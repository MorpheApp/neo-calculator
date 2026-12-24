plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    // Not applied anywhere. It sets the Kotlin version that the Android plugin uses.
    alias(libs.plugins.kotlin.android) apply false
}
