package app.morphe.neoads

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.annotation.LayoutRes
import androidx.annotation.StringRes
import kotlin.random.Random

internal class NeoAd(@DrawableRes val icon: Int, @StringRes val title: Int, @StringRes val text: Int) {
    fun showIn(view: View) {
        view.findViewById<ImageView>(R.id.neoads_icon).setImageResource(icon)
        view.findViewById<TextView>(R.id.neoads_title).setText(title)
        view.findViewById<TextView>(R.id.neoads_text).setText(text)
    }
}

internal class NeoFullscreenAd(
    @LayoutRes val layout: Int,
    @ColorRes val background: Int = 0,
    @ColorRes val rays: Int = 0,
    val whiteTop: Boolean = false,
    val whiteBottom: Boolean = false,
    val texts: Map<Int, Int> = emptyMap(),
    val slowTimer: Boolean = false,
)

internal object NeoAdInventory {
    private val small = listOf(
        NeoAd(R.drawable.neoads_ic_cloud, R.string.neoads_abacus_title, R.string.neoads_abacus_text),
        NeoAd(R.drawable.neoads_ic_soup_kitchen, R.string.neoads_spoon_title, R.string.neoads_spoon_text),
        NeoAd(R.drawable.neoads_ic_pets, R.string.neoads_pigeon_title, R.string.neoads_pigeon_text),
        NeoAd(R.drawable.neoads_ic_house, R.string.neoads_house_title, R.string.neoads_house_text),
        NeoAd(R.drawable.neoads_ic_air, R.string.neoads_crunch_title, R.string.neoads_crunch_text),
        NeoAd(R.drawable.neoads_ic_breakfast_dining, R.string.neoads_toast_title, R.string.neoads_toast_text),
        NeoAd(R.drawable.neoads_ic_local_gas_station, R.string.neoads_fuel_title, R.string.neoads_fuel_text),
        NeoAd(R.drawable.neoads_ic_work, R.string.neoads_junior_title, R.string.neoads_junior_text),
        NeoAd(R.drawable.neoads_ic_flight, R.string.neoads_flight_title, R.string.neoads_flight_text),
        NeoAd(R.drawable.neoads_ic_print, R.string.neoads_ink_title, R.string.neoads_ink_text),
        NeoAd(R.drawable.neoads_ic_trending_up, R.string.neoads_coin_title, R.string.neoads_coin_text),
        NeoAd(R.drawable.neoads_ic_apparel, R.string.neoads_clothes_title, R.string.neoads_clothes_text),
        NeoAd(R.drawable.neoads_ic_fitness_center, R.string.neoads_gym_title, R.string.neoads_gym_text),
        NeoAd(R.drawable.neoads_ic_airline_seat_recline_extra, R.string.neoads_seat_title, R.string.neoads_seat_text),
        NeoAd(R.drawable.neoads_ic_chair, R.string.neoads_desk_title, R.string.neoads_desk_text),
        NeoAd(R.drawable.neoads_ic_movie, R.string.neoads_film_title, R.string.neoads_film_text),
        NeoAd(R.drawable.neoads_ic_tv, R.string.neoads_stream_title, R.string.neoads_stream_text),
        NeoAd(R.drawable.neoads_ic_kitchen, R.string.neoads_fridge_title, R.string.neoads_fridge_text),
        NeoAd(R.drawable.neoads_ic_confirmation_number, R.string.neoads_ticket_title, R.string.neoads_ticket_text),
        NeoAd(R.drawable.neoads_ic_sell, R.string.neoads_deal_title, R.string.neoads_deal_text),
        NeoAd(R.drawable.neoads_ic_smartphone, R.string.neoads_phone_title, R.string.neoads_phone_text),
        NeoAd(R.drawable.neoads_ic_format_paint, R.string.neoads_landlord_title, R.string.neoads_landlord_text),
        NeoAd(R.drawable.neoads_ic_moped, R.string.neoads_driver_title, R.string.neoads_driver_text),
        NeoAd(R.drawable.neoads_ic_self_improvement, R.string.neoads_breathe_title, R.string.neoads_breathe_text),
    )
    private val fullscreen = listOf(
        deal(
            R.color.neoads_spoon_background,
            R.color.neoads_spoon_rays,
            R.string.neoads_full_spoon_alert,
            R.string.neoads_full_spoon_emoji,
            R.string.neoads_full_spoon_badge,
            R.string.neoads_full_spoon_title,
            R.string.neoads_full_spoon_action,
            R.string.neoads_full_spoon_legal,
            slowTimer = true,
        ),
        install(
            R.string.neoads_full_toast_emoji,
            R.string.neoads_full_toast_name,
            R.string.neoads_full_toast_rank,
            R.string.neoads_full_toast_text,
            R.string.neoads_full_toast_review,
        ),
        NeoFullscreenAd(
            R.layout.neoads_fullscreen_quiz,
            R.color.neoads_quiz_background,
            R.color.neoads_quiz_rays,
            texts = mapOf(R.id.neoads_action to R.string.neoads_quiz_action),
        ),
        deal(
            R.color.neoads_flight_background,
            R.color.neoads_flight_rays,
            R.string.neoads_full_flight_alert,
            R.string.neoads_full_flight_emoji,
            R.string.neoads_full_flight_badge,
            R.string.neoads_full_flight_title,
            R.string.neoads_full_flight_action,
            R.string.neoads_full_flight_legal,
        ),
        install(
            R.string.neoads_full_driver_emoji,
            R.string.neoads_full_driver_name,
            R.string.neoads_full_driver_rank,
            R.string.neoads_full_driver_text,
            R.string.neoads_full_driver_review,
        ),
        NeoFullscreenAd(
            R.layout.neoads_fullscreen_warning,
            whiteTop = true,
            whiteBottom = true,
            texts = mapOf(R.id.neoads_action to R.string.neoads_warning_action),
        ),
        deal(
            R.color.neoads_fuel_background,
            R.color.neoads_fuel_rays,
            R.string.neoads_full_fuel_alert,
            R.string.neoads_full_fuel_emoji,
            R.string.neoads_full_fuel_badge,
            R.string.neoads_full_fuel_title,
            R.string.neoads_full_fuel_action,
            R.string.neoads_full_fuel_legal,
        ),
        install(
            R.string.neoads_full_family_emoji,
            R.string.neoads_full_family_name,
            R.string.neoads_full_family_rank,
            R.string.neoads_full_family_text,
            R.string.neoads_full_family_review,
        ),
        deal(
            R.color.neoads_house_background,
            R.color.neoads_house_rays,
            R.string.neoads_full_house_alert,
            R.string.neoads_full_house_emoji,
            R.string.neoads_full_house_badge,
            R.string.neoads_full_house_title,
            R.string.neoads_full_house_action,
            R.string.neoads_full_house_legal,
        ),
        install(
            R.string.neoads_full_breathe_emoji,
            R.string.neoads_full_breathe_name,
            R.string.neoads_full_breathe_rank,
            R.string.neoads_full_breathe_text,
            R.string.neoads_full_breathe_review,
        ),
    )
    private var smallPosition = Random.nextInt(small.size)
    private var fullscreenPosition = Random.nextInt(fullscreen.size)

    fun nextSmall(): NeoAd = small[smallPosition++ % small.size]

    fun nextFullscreenIndex(): Int = fullscreenPosition++ % fullscreen.size

    fun fullscreen(index: Int): NeoFullscreenAd = fullscreen[index]

    private fun deal(
        @ColorRes background: Int,
        @ColorRes rays: Int,
        @StringRes alert: Int,
        @StringRes emoji: Int,
        @StringRes badge: Int,
        @StringRes title: Int,
        @StringRes action: Int,
        @StringRes legal: Int,
        slowTimer: Boolean = false,
    ) = NeoFullscreenAd(
        R.layout.neoads_fullscreen_deal,
        background,
        rays,
        texts = mapOf(
            R.id.neoads_alert to alert,
            R.id.neoads_emoji to emoji,
            R.id.neoads_badge to badge,
            R.id.neoads_title to title,
            R.id.neoads_action to action,
            R.id.neoads_legal to legal,
        ),
        slowTimer = slowTimer,
    )

    private fun install(
        @StringRes emoji: Int,
        @StringRes name: Int,
        @StringRes rank: Int,
        @StringRes text: Int,
        @StringRes review: Int,
    ) = NeoFullscreenAd(
        R.layout.neoads_fullscreen_install,
        R.color.neoads_install_background,
        R.color.neoads_install_rays,
        whiteBottom = true,
        texts = mapOf(
            R.id.neoads_hero_start to emoji,
            R.id.neoads_hero to emoji,
            R.id.neoads_hero_end to emoji,
            R.id.neoads_emoji to emoji,
            R.id.neoads_title to name,
            R.id.neoads_rank to rank,
            R.id.neoads_text to text,
            R.id.neoads_review to review,
            R.id.neoads_action to R.string.neoads_install_action,
        ),
    )
}
