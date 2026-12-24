package app.morphe.neoads

class NeoNativeAd internal constructor(internal val content: NeoAd) {
    companion object {
        @JvmStatic
        fun load(): NeoNativeAd = NeoNativeAd(NeoAdInventory.nextSmall())
    }
}
