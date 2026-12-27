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

### Requisitos del teléfono

- **Android 10 o más nuevo**, con Android Auto y servicios de Google (Play Store). **No funciona en iPhone** ni en Huawei sin Google.
- Cualquier marca: Pixel, Samsung, Motorola, Xiaomi, OPPO, etc. No usa código nativo, así que corre en cualquier procesador.
- **Xiaomi, Redmi, POCO, OPPO, Realme y Vivo** cierran apps en segundo plano para ahorrar batería. En esos teléfonos ve a Ajustes → Apps → Emgrand Link → Batería → **Sin restricciones**; si no, la conexión puede cortarse.
- **Samsung:** si usas DeX, desactívalo mientras conectas el auto.

### Pantallas del auto

La app se conecta a pantallas que usan el enlace **CarbitLink** o **QDLink** (las que ya traen una app de "enlace con el teléfono"). Otros modelos Geely con la misma pantalla probablemente funcionan, pero no están probados. Si lo pruebas en otro auto, abre un *issue* con modelo, año y resultado.

## Qué cambia respecto a AA Bridge

- **Interfaz y ajustes en español**, con los mismos pasos de configuración que el original.
- **Valores de pantalla ajustados para pantallas anchas** (1080p, DPI 240): caben más apps en la barra lateral, aparece el botón de todas las apps y la pantalla se divide en mapa y música.
- **Vigilante del video:** si la imagen hacia el auto se congela mientras Android Auto sigue activo (pasó en pruebas reales al usar la voz), se reinicia sola en un par de segundos.
- **Sin solicitudes de donación ni actualizaciones automáticas:** cada versión se descarga e instala a mano.
- **Modo Espejo (beta):** muestra la pantalla de tu teléfono en la pantalla del auto para ver YouTube, TikTok o jugar **estacionado**. Ver detalles abajo.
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

## Modo Espejo (beta)

Con el auto conectado, abre Emgrand Link y toca **"Ver YouTube en el auto"** (abre YouTube directo) o **"Ver mi teléfono en el auto (beta)"**. Android te pedirá permiso para compartir la pantalla: elige **pantalla completa**. Para regresar, toca **"Volver a Android Auto"**.

- **Solo para ver:** se controla tocando el teléfono, no la pantalla del auto.
- **No inicia si el GPS detecta que el auto va en movimiento**, y si el auto avanza (velocidad sostenida y más de 40 m recorridos) regresa solo a Android Auto.
- La primera vez debes aceptar un aviso de seguridad.
- **Horizontal automático:** si das el permiso «Modificar ajustes del sistema», el teléfono gira a horizontal mientras el espejo está activo (para que el video llene la pantalla) y regresa a como estaba al salir. Las apps que solo funcionan en vertical se quedan en vertical.
- El audio sale por el Bluetooth del teléfono.
- Netflix, Prime Video, Disney+ y apps de bancos se ven en negro: bloquean la captura de pantalla.
- Es una función **en prueba**: puede fallar o no funcionar en tu pantalla.

> ⚠️ **Úsalo solo estacionado.** Ver videos o manipular el teléfono mientras manejas es peligroso e ilegal. El bloqueo por GPS es una ayuda, no una garantía: sin buena señal (estacionamientos techados, túneles) puede tardar en activarse o no activarse. Tú eres responsable de cómo lo usas.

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
