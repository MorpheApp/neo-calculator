package app.morphe.neoads

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout

class NeoBannerView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : FrameLayout(context, attrs) {
    var adListener: NeoAdListener? = null

    init {
        LayoutInflater.from(context).inflate(R.layout.neoads_banner, this, true)
        visibility = View.GONE
        setOnClickListener { NeoAdLandingPage.open(context) }
        findViewById<View>(R.id.neoads_close).setOnClickListener { onCloseClick() }
    }

    fun loadAd() {
        NeoAdInventory.nextSmall().showIn(this)
        visibility = View.VISIBLE
        adListener?.onAdLoaded()
    }

    fun onCloseClick() {
        NeoAdLandingPage.open(context)
    }
}
