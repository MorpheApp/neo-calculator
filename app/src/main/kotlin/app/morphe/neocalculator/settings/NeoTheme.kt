package app.morphe.neocalculator.settings

import androidx.annotation.ColorRes
import androidx.annotation.StringRes
import androidx.annotation.StyleRes
import app.morphe.neocalculator.R

enum class NeoTheme(
    val id: String,
    @StringRes val label: Int,
    @StyleRes val style: Int,
    @ColorRes val background: Int,
    @ColorRes val text: Int,
    val isLight: Boolean = false,
    val needsPlus: Boolean = false,
) {
    SLATE("slate", R.string.theme_slate, R.style.Theme_Neo_Slate, R.color.slate_background, R.color.slate_text),
    DARK("dark", R.string.theme_dark, R.style.Theme_Neo_Dark, R.color.dark_background, R.color.dark_text),
    PINK(
        "pink", R.string.theme_pink, R.style.Theme_Neo_Pink, R.color.pink_background, R.color.pink_text,
        isLight = true, needsPlus = true,
    ),
    BACKLIT(
        "backlit", R.string.theme_backlit, R.style.Theme_Neo_Backlit, R.color.backlit_background, R.color.backlit_text,
        needsPlus = true,
    ),
}
