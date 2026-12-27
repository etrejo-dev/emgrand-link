package dev.caraalink.video

import android.content.Context
import android.provider.Settings
import android.view.Surface
import androidx.preference.PreferenceManager

/**
 * Emgrand Link: pone el teléfono en horizontal mientras el espejo está activo,
 * para que videos y juegos llenen la pantalla ancha del auto.
 * Requiere el permiso especial "Modificar ajustes del sistema" (lo da el usuario una vez).
 * Guarda los valores originales para restaurarlos al salir, aunque la app se cierre a medias.
 */
object RotationHelper {
    private const val KEY_SAVED = "rotation_saved"
    private const val KEY_AUTO = "rotation_saved_auto"
    private const val KEY_USER = "rotation_saved_user"

    fun canChange(ctx: Context): Boolean = Settings.System.canWrite(ctx)

    fun forceLandscape(ctx: Context): Boolean {
        if (!canChange(ctx)) return false
        val cr = ctx.contentResolver
        val prefs = PreferenceManager.getDefaultSharedPreferences(ctx)
        return runCatching {
            if (!prefs.getBoolean(KEY_SAVED, false)) {
                prefs.edit()
                    .putInt(KEY_AUTO, Settings.System.getInt(cr, Settings.System.ACCELEROMETER_ROTATION, 1))
                    .putInt(KEY_USER, Settings.System.getInt(cr, Settings.System.USER_ROTATION, Surface.ROTATION_0))
                    .putBoolean(KEY_SAVED, true).apply()
            }
            Settings.System.putInt(cr, Settings.System.ACCELEROMETER_ROTATION, 0)
            Settings.System.putInt(cr, Settings.System.USER_ROTATION, Surface.ROTATION_90)
        }.getOrDefault(false)
    }

    fun restore(ctx: Context) {
        val prefs = PreferenceManager.getDefaultSharedPreferences(ctx)
        if (!prefs.getBoolean(KEY_SAVED, false) || !canChange(ctx)) return
        val cr = ctx.contentResolver
        runCatching {
            Settings.System.putInt(cr, Settings.System.USER_ROTATION, prefs.getInt(KEY_USER, Surface.ROTATION_0))
            Settings.System.putInt(cr, Settings.System.ACCELEROMETER_ROTATION, prefs.getInt(KEY_AUTO, 1))
        }
        prefs.edit().putBoolean(KEY_SAVED, false).apply()
    }
}
