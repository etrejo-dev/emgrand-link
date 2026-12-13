package dev.caraalink.video

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import dev.caraalink.service.UsbLinkForegroundService

/** Sin interfaz propia: solo pide a Android permiso para compartir la pantalla y se cierra. */
class MirrorActivity : ComponentActivity() {
    private val launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val data = result.data
        if (result.resultCode == Activity.RESULT_OK && data != null) {
            val intent = Intent(this, UsbLinkForegroundService::class.java)
                .setAction(UsbLinkForegroundService.ACTION_MIRROR_START)
                .putExtra(UsbLinkForegroundService.EXTRA_MIRROR_CODE, result.resultCode)
                .putExtra(UsbLinkForegroundService.EXTRA_MIRROR_DATA, data)
            startForegroundService(intent)
        }
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            val mpm = getSystemService(MediaProjectionManager::class.java)
            launcher.launch(mpm.createScreenCaptureIntent())
        }
    }
}
