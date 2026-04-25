# NotifyMe — Laboratorio Unidad 7
**Aplicaciones Móviles | Ingeniería de Sistemas | UDES 2026**

Implementación de permisos en tiempo de ejecución con Activity Result API,
canales de notificación compatibles con Android 8+ y recepción de
notificaciones push mediante Firebase Cloud Messaging.

---

## Setup Firebase

1. Crear un proyecto en [console.firebase.google.com](https://console.firebase.google.com)
2. Agregar una app Android con el package `com.udes.notifyme`
3. Descargar `google-services.json` y copiarlo en la carpeta `app/`
4. Sincronizar el proyecto con Gradle

---

## Canales de Notificación Implementados

| Canal | ID | Importancia | Descripción |
|---|---|---|---|
| Notificaciones Generales | `channel_general` | DEFAULT | Avisos del curso y recordatorios |
| Alertas Urgentes | `channel_urgent` | HIGH | Entregas próximas y fechas límite |
| Sincronización Silenciosa | `channel_silent` | MIN | Actualizaciones en segundo plano |

Los canales se crean en `NotifyMeApp.onCreate()` antes de cualquier notificación.

---

## Estructura del Proyecto
app/src/main/
├── java/com/udes/notifyme/
│   ├── NotifyMeApp.kt                  # Application — inicializa canales
│   ├── MainActivity.kt                 # UI principal con Jetpack Compose
│   ├── PermissionManager.kt            # Flujo completo de permisos en runtime
│   ├── NotificationChannelManager.kt   # Configuración de canales
│   └── NotifyMeMessagingService.kt     # Servicio FCM
└── AndroidManifest.xml

---

## Checkpoints Verificados

### ✅ Checkpoint 1: Permisos y Canales
- `POST_NOTIFICATIONS` declarado en AndroidManifest.xml
- Diálogo de rationale mostrado si el permiso fue negado previamente
- 3 canales visibles en Ajustes → Apps → NotifyMe → Notificaciones
- Cada canal con nombre, descripción e importancia correcta

**Evidencia:**

![App principal](capturas/01_app_principal.png)
![Canales en sistema](capturas/02_canales_sistema.png)
![Canal general detalle](capturas/03_canal_general_detalle.png)
![Canal urgente detalle](capturas/04_canal_urgente_detalle.png)

### ✅ Checkpoint 2: Recepción FCM
- Token FCM visible en Logcat con tag "FCM" al iniciar la app
- Notificación recibida desde Firebase Console
- Notificación con `type=urgent` aparece en canal de alta importancia (heads-up)
- Tap en notificación abre MainActivity correctamente

**Evidencia:**

![Token FCM en Logcat](capturas/06_logcat_token_fcm.png)


### ✅ Checkpoint 3: Permiso Denegado
- La app no falla si se niega `POST_NOTIFICATIONS`
- `shouldShowRequestPermissionRationale()` retorna true y muestra el diálogo
- El botón "Cancelar" cierra el diálogo sin solicitar el permiso

**Evidencia:**

![Permiso denegado](capturas/05_permiso_denegado.png)
---

## Cómo ejecutar

1. Clonar el repositorio: https://github.com/Johan09CD/Carre-o-post1-u7-Apps
2. Agregar tu propio `google-services.json` en `app/`
3. Abrir en Android Studio Hedgehog o superior
4. SDK mínimo: API 26 (Android 8.0)
5. Ejecutar en dispositivo o emulador con API 26+