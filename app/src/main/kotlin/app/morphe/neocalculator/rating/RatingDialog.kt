package app.morphe.neocalculator.rating

import android.content.Context
import android.view.ViewGroup
import android.widget.Toast
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class RatingDialog(context: Context) : PopupDialog(context, R.string.rating_title, R.string.rating_text) {
    private val stars by lazy { findViewById<ViewGroup>(R.id.rating_stars) }
    private var rating = 5

    init {
        addContent(R.layout.popup_stars)
        for (i in 0 until stars.childCount) {
            val star = stars.getChildAt(i)
            star.contentDescription = context.resources.getQuantityString(R.plurals.rating_stars, i + 1, i + 1)
            star.setOnClickListener { select(i + 1) }
        }
        select(rating)
        setSecondary(R.string.rating_later)
        setPrimary(R.string.rating_send) {
            RatingReminder(context).onRated()
            val thanks = if (rating == 5) R.string.rating_thanks_high else R.string.rating_thanks_low
            Toast.makeText(context, thanks, Toast.LENGTH_LONG).show()
        }
    }

    private fun select(count: Int) {
        rating = count
        for (i in 0 until stars.childCount) stars.getChildAt(i).isSelected = i < count
    }
}
