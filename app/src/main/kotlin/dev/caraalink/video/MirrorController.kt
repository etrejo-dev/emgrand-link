package dev.caraalink.video

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import dev.caraalink.diagnostics.DiagnosticLogger

/**
 * Emgrand Link — modo Espejo (versión 1, solo para ver).
 *
 * La pantalla del teléfono se manda al auto por el mismo codificador que usa Android Auto.
 * No se controla desde la pantalla del auto (sin permiso de accesibilidad, a propósito).
 * Si el GPS detecta que el auto avanza, regresa solo a Android Auto.
 */
object MirrorController {
    /** Para la interfaz: true mientras el espejo está en la pantalla del auto. */
    var active by mutableStateOf(false)
        private set

    private val main = Handler(Looper.getMainLooper())
    private var projection: MediaProjection? = null
    private var appContext: Context? = null
    private var logger: DiagnosticLogger? = null
    private var locationManager: LocationManager? = null
    private var fastReadings = 0

    /** Llamado por el servicio en primer plano, ya con el tipo mediaProjection activo. */
    fun start(context: Context, resultCode: Int, data: Intent) {
        val ctx = context.applicationContext
        appContext = ctx
        val log = DiagnosticLogger(ctx, "mirror").also { logger = it }
        val car = CarDisplay.active
        if (car == null) {
            toast(ctx, "Conecta el auto primero")
            log.log("start: no hay auto conectado")
            return
        }
        val mpm = ctx.getSystemService(MediaProjectionManager::class.java)
        val mp = try {
            mpm.getMediaProjection(resultCode, data)
        } catch (e: Exception) {
            log.log("getMediaProjection falló: $e"); null
        } ?: run { toast(ctx, "No se pudo iniciar el espejo"); return }
        // Android 14+: hay que registrar el callback antes de crear la pantalla virtual.
        mp.registerCallback(object : MediaProjection.Callback() {
            override fun onStop() {
                main.post { if (projection === mp) stop("detenido por el sistema") }
            }
        }, main)
        projection = mp
        car.startMirror(mp) { ok ->
            if (ok) {
                active = true
                fastReadings = 0
                startSpeedWatch(ctx)
                log.log("espejo activo")
            } else {
                runCatching { mp.stop() }
                projection = null
                toast(ctx, "No se pudo mostrar el teléfono en el auto")
            }
        }
    }

    fun stop(reason: String) {
        logger?.log("stop: $reason")
        stopSpeedWatch()
        CarDisplay.active?.stopMirror()
        projection?.let { runCatching { it.stop() } }
        projection = null
        active = false
    }

    /** La sesión con el auto terminó (cable desconectado, etc.). */
    fun onCarGone() = main.post {
        if (projection != null || active) stop("auto desconectado")
    }

    // --- Regreso automático a Android Auto al avanzar ---

    @SuppressLint("MissingPermission")
    private fun startSpeedWatch(ctx: Context) {
        if (ctx.checkSelfPermission(android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            logger?.log("sin permiso de ubicación: el bloqueo por movimiento no está activo")
            toast(ctx, "Sin permiso de ubicación: el espejo no se detendrá al avanzar")
            return
        }
        val lm = ctx.getSystemService(LocationManager::class.java) ?: return
        locationManager = lm
        runCatching { lm.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000L, 0f, speedListener, Looper.getMainLooper()) }
            .onFailure { logger?.log("GPS no disponible: $it") }
    }

    private fun stopSpeedWatch() {
        locationManager?.let { runCatching { it.removeUpdates(speedListener) } }
        locationManager = null
        fastReadings = 0
    }

    private val speedListener = LocationListener { loc: Location ->
        // 2 lecturas seguidas arriba de ~8 km/h = el auto va avanzando.
        if (loc.hasSpeed() && loc.speed > 2.2f) fastReadings++ else fastReadings = 0
        if (fastReadings >= 2 && active) {
            appContext?.let { toast(it, "Auto en movimiento: regresando a Android Auto") }
            stop("movimiento ${"%.1f".format(loc.speed * 3.6f)} km/h")
        }
    }

    private fun toast(ctx: Context, msg: String) = main.post { Toast.makeText(ctx, msg, Toast.LENGTH_LONG).show() }
}
