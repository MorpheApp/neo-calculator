package app.morphe.neocalculator.integrity

import android.content.Context
import android.content.pm.PackageManager
import android.content.pm.Signature
import android.os.Build
import app.morphe.neocalculator.PatchTarget
import java.security.MessageDigest

class SignatureCheck(private val context: Context) {
    @PatchTarget
    fun isOriginal(): Boolean {
        val digest = MessageDigest.getInstance("SHA-256")
        return signatures().any { signature ->
            digest.digest(signature.toByteArray()).joinToString("") { "%02x".format(it) } == ORIGINAL_SIGNATURE
        }
    }

    @Suppress("DEPRECATION")
    private fun signatures(): Array<Signature> {
        val packages = context.packageManager
        val signatures = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            packages.getPackageInfo(context.packageName, PackageManager.GET_SIGNING_CERTIFICATES)
                .signingInfo?.apkContentsSigners
        } else {
            packages.getPackageInfo(context.packageName, PackageManager.GET_SIGNATURES).signatures
        }
        return signatures ?: emptyArray()
    }

    private companion object {
        const val ORIGINAL_SIGNATURE = "27dc5c7e29e4204c27f61c12aeb32ba28a86143cacfb4d8da055bca4add69e0d"
    }
}
