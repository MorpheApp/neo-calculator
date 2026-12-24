package app.morphe.neoads

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout

class NeoNativeAdView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : FrameLayout(context, attrs) {
    init {
        LayoutInflater.from(context).inflate(R.layout.neoads_banner, this, true)
        setOnClickListener { NeoAdLandingPage.open(context) }
        findViewById<View>(R.id.neoads_close).setOnClickListener { onCloseClick() }
    }

    fun setAd(ad: NeoNativeAd) = ad.content.showIn(this)

    fun onCloseClick() {
        NeoAdLandingPage.open(context)
    }
}
