package dev.caraalink.video

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.location.LocationManager
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import android.os.SystemClock
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.preference.PreferenceManager
import dev.caraalink.service.UsbLinkForegroundService

/**
 * Sin interfaz propia. Antes de compartir la pantalla:
 *  1) La primera vez, el usuario acepta el aviso de seguridad.
 *  2) Si el GPS reciente dice que el auto va en movimiento, no se inicia.
 * Luego pide a Android el permiso de compartir pantalla y se cierra.
 */
class MirrorActivity : ComponentActivity() {
    private val launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val data = result.data
        if (result.resultCode == Activity.RESULT_OK && data != null) {
            val intent = Intent(this, UsbLinkForegroundService::class.java)
                .setAction(UsbLinkForegroundService.ACTION_MIRROR_START)
                .putExtra(UsbLinkForegroundService.EXTRA_MIRROR_CODE, result.resultCode)
                .putExtra(UsbLinkForegroundService.EXTRA_MIRROR_DATA, data)
            startForegroundService(intent)
            // Abrir la app pedida (p. ej. YouTube) ya con el espejo arrancando.
            openRequestedApp()
        }
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState != null) return
        if (isMovingNow()) {
            Toast.makeText(this, "Detén el auto para usar el espejo", Toast.LENGTH_LONG).show()
            finish()
            return
        }
        val prefs = PreferenceManager.getDefaultSharedPreferences(this)
        if (prefs.getBoolean(KEY_ACCEPTED, false)) {
            askRotationThenCapture()
            return
        }
        AlertDialog.Builder(this, android.R.style.Theme_DeviceDefault_Dialog_Alert)
            .setTitle("Modo Espejo (beta)")
            .setMessage(
                "Muestra la pantalla de tu teléfono en la pantalla del auto.\n\n" +
                "• Úsalo solo con el auto estacionado.\n" +
                "• Si el GPS detecta que el auto avanza, regresa solo a Android Auto.\n" +
                "• Es una función en prueba: puede fallar.\n\n" +
                "Ver videos o usar el teléfono mientras manejas es peligroso e ilegal. " +
                "Usas esta función bajo tu propia responsabilidad."
            )
            .setPositiveButton("Entiendo y acepto") { _, _ ->
                prefs.edit().putBoolean(KEY_ACCEPTED, true).apply()
                askRotationThenCapture()
            }
            .setNegativeButton("Cancelar") { _, _ -> finish() }
            .setOnCancelListener { finish() }
            .show()
    }

    /** Una sola vez: ofrece el permiso para poner el teléfono en horizontal durante el espejo. */
    private fun askRotationThenCapture() {
        val prefs = PreferenceManager.getDefaultSharedPreferences(this)
        if (RotationHelper.canChange(this) || prefs.getBoolean(KEY_ROTATION_ASKED, false)) {
            requestCapture(); return
        }
        prefs.edit().putBoolean(KEY_ROTATION_ASKED, true).apply()
        AlertDialog.Builder(this, android.R.style.Theme_DeviceDefault_Dialog_Alert)
            .setTitle("Pantalla horizontal automática")
            .setMessage("Para que videos y juegos llenen la pantalla del auto, Emgrand Link puede girar tu teléfono a horizontal mientras el espejo está activo, y regresarlo como estaba al salir.\n\nPara eso Android pide el permiso «Modificar ajustes del sistema». Actívalo en la siguiente pantalla, regresa a Emgrand Link y vuelve a tocar el botón.")
            .setPositiveButton("Dar permiso") { _, _ ->
                runCatching {
                    startActivity(Intent(android.provider.Settings.ACTION_MANAGE_WRITE_SETTINGS)
                        .setData(android.net.Uri.parse("package:$packageName")))
                }
                finish()
            }
            .setNegativeButton("Ahora no") { _, _ -> requestCapture() }
            .setOnCancelListener { requestCapture() }
            .show()
    }

    private fun openRequestedApp() {
        val pkg = getIntent().getStringExtra(EXTRA_OPEN_APP) ?: return
        val launch = packageManager.getLaunchIntentForPackage(pkg)
        if (launch == null) {
            Toast.makeText(this, "No encontré la app en tu teléfono", Toast.LENGTH_LONG).show()
            return
        }
        runCatching { startActivity(launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
    }

    private fun requestCapture() {
        val mpm = getSystemService(MediaProjectionManager::class.java)
        launcher.launch(mpm.createScreenCaptureIntent())
    }

    /** Última lectura de GPS de hace menos de 30 s con velocidad mayor a ~8 km/h. */
    private fun isMovingNow(): Boolean {
        if (checkSelfPermission(android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) return false
        val lm = getSystemService(LocationManager::class.java) ?: return false
        val loc = runCatching { lm.getLastKnownLocation(LocationManager.GPS_PROVIDER) }.getOrNull() ?: return false
        val ageMs = (SystemClock.elapsedRealtimeNanos() - loc.elapsedRealtimeNanos) / 1_000_000
        return ageMs < 30_000 && loc.hasSpeed() && loc.speed > 2.2f
    }

    companion object {
        private const val KEY_ACCEPTED = "mirror_safety_accepted_v1"
        private const val KEY_ROTATION_ASKED = "mirror_rotation_asked_v1"
        const val EXTRA_OPEN_APP = "open_app"
    }
}
