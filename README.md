# Emgrand Link

**Android Auto en la pantalla de tu Geely, en español y sin costo.**

Emgrand Link convierte la pantalla original de autos Geely con enlace de teléfono (CarbitLink / QDLink) en una pantalla de **Android Auto** completa: Google Maps, Waze, Uber Driver, Spotify, Amazon Music, WhatsApp por voz y Gemini, todo en la pantalla del auto.

Es una versión adaptada de [AA Bridge](https://github.com/alimorgaan/AA-Bridge) de Ali Morgan, que a su vez se basa en [CarAALink](https://github.com/JObersi10/CarAALink) de JObersi10.

> 🇬🇧 *Spanish-language fork of AA Bridge tuned for the Geely Emgrand 2026 (1920×720 CarbitLink/QDLink head unit): Spanish UI, no donation prompts, no auto-updates, display defaults tuned for wide screens, and an encoder watchdog that recovers frozen video automatically.*

---

## Probado en

| Auto | Pantalla | Teléfono | Estado |
|---|---|---|---|
| Geely Emgrand 2026 (México) | 1920×720, enlace QDLink | Google Pixel 10 Pro | ✅ Funciona por cable |

Otros modelos Geely con la misma pantalla probablemente funcionan, pero no están probados. Si lo pruebas en otro auto, abre un *issue* con modelo, año y resultado.

## Qué cambia respecto a AA Bridge

- **Interfaz y ajustes en español**, con los mismos pasos de configuración que el original.
- **Valores de pantalla ajustados para pantallas anchas** (1080p, DPI 240): caben más apps en la barra lateral, aparece el botón de todas las apps y la pantalla se divide en mapa y música.
- **Vigilante del video:** si la imagen hacia el auto se congela mientras Android Auto sigue activo (pasó en pruebas reales al usar la voz), se reinicia sola en un par de segundos.
- **Sin solicitudes de donación ni actualizaciones automáticas:** cada versión se descarga e instala a mano.
- **Nombre de paquete propio** (`mx.etrejo.emgrandlink`): puede convivir con el original, aunque conviene usar solo una.

## Instalación

1. Descarga `Emgrand-Link.apk` desde [**Releases**](../../releases/latest) y ábrelo en tu teléfono (Android 10 o más nuevo).
   Android te pedirá permitir instalar apps de esa fuente; si Play Protect avisa de "app desconocida", elige *Instalar de todas formas*.
2. Si tenías AA Bridge, desinstálalo para que no se peleen el USB del auto.
3. Abre Emgrand Link y sigue los pasos:
   - Permite notificaciones, ubicación y micrófono.
   - En Android Auto → Configuración, toca **«Versión»** 10 veces para activar el modo desarrollador.
   - En Android Auto toca **⋮ → «Iniciar servidor de la unidad principal»**.
4. Conecta el cable USB al auto y elige **Emgrand Link → Siempre**.

### Consejos

- Usa un cable USB **de datos**, bueno y corto.
- Puedes apagar la pantalla del teléfono mientras manejas: la app sigue funcionando y el teléfono se calienta menos.
- Para que Android Auto abra Google Maps en lugar de otra app de mapas, ábrelo una vez con la voz: *"Abrir Google Maps"*.

## Seguridad y aviso legal

- **No manipules el teléfono ni la pantalla mientras manejas.** Usa la voz.
- Esta app **no modifica el auto**: solo corre en tu teléfono y usa la función de enlace que la pantalla ya trae.
- Depende del modo desarrollador de Android Auto. Una actualización de Android Auto o de la pantalla del auto podría dejarla sin funcionar; se usa **bajo tu propio riesgo y sin garantía**.
- Proyecto independiente. **No está afiliado** a Google, Geely ni a los autores originales. Android Auto es marca de Google LLC; Geely y Emgrand son marcas de sus respectivos dueños.

## Créditos y licencia

- [Ali Morgan](https://github.com/alimorgaan) — AA Bridge.
- [JObersi10](https://github.com/JObersi10) — CarAALink.
- Adaptación al español y para Geely Emgrand: [Eduardo Trejo (@etrejo-dev)](https://github.com/etrejo-dev).

Licencia **GPL-3.0** (ver [`LICENSE`](LICENSE)). Puedes usar, estudiar, modificar y compartir esta app; si la distribuyes modificada, debes compartir también su código bajo la misma licencia.
