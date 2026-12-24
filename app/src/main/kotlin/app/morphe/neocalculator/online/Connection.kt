package app.morphe.neocalculator.online

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

class Connection(context: Context) {
    private val manager = context.getSystemService(ConnectivityManager::class.java)

    fun isAvailable(): Boolean = manager.getNetworkCapabilities(manager.activeNetwork)
        ?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true
}
