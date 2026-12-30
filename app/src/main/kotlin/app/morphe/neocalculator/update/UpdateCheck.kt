package app.morphe.neocalculator.update

import android.content.Context
import android.util.Log
import androidx.core.content.edit
import app.morphe.neocalculator.PatchTarget
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

class UpdateCheck(context: Context) {
    private val preferences = context.getSharedPreferences("update", Context.MODE_PRIVATE)
    val installedVersion: String = context.packageManager.getPackageInfo(context.packageName, 0).versionName.orEmpty()

    /** The last known release, when it is newer than this app. Also works without a connection. */
    fun newerVersion(): String? =
        preferences.getString(LATEST_VERSION, null)?.takeIf { Version.isNewer(it, installedVersion) }

    /** Keeps the last known release when there is no connection or no usable answer. */
    fun refresh() {
        val version = download() ?: return
        preferences.edit { putString(LATEST_VERSION, version) }
    }

    @PatchTarget
    fun download(): String? {
        return try {
            val connection = URL(LATEST_RELEASE_URL).openConnection() as HttpURLConnection
            connection.connectTimeout = TIMEOUT_MILLISECONDS
            connection.readTimeout = TIMEOUT_MILLISECONDS
            try {
                val release = JSONObject(connection.inputStream.bufferedReader().use { it.readText() })
                release.getString("tag_name").removePrefix("v")
            } finally {
                connection.disconnect()
            }
        } catch (e: IOException) {
            unavailable(e)
        } catch (e: JSONException) {
            unavailable(e)
        }
    }

    private fun unavailable(cause: Exception): String? {
        Log.w("UpdateCheck", "Could not check for a new release", cause)
        return null
    }

    private companion object {
        const val LATEST_RELEASE_URL = "https://api.github.com/repos/MorpheApp/neo-calculator/releases/latest"
        const val LATEST_VERSION = "latest_version"
        const val TIMEOUT_MILLISECONDS = 5000
    }
}
