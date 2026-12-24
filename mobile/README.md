# Essential Office Suite for Android

Aplicación móvil nativa en Kotlin y Jetpack Compose.

## Incluye

- Tema Material 3 con color dinámico, tipografía expresiva y formas redondeadas grandes.
- Navegación inferior para Inicio, Documentos y Conector MCP.
- Lista de documentos con creación local de nuevos elementos.
- Vista previa del Conector MCP con cuenta.

## Abrir en Android Studio

1. Instala Android Studio con Android SDK 35 y JDK 17.
2. Abre la carpeta `mobile` como proyecto Gradle.
3. Ejecuta la configuración `app` en un dispositivo con Android 8.0 o superior.

## Compilar desde terminal

```bash
cd mobile
./gradlew assembleDebug
```

El APK se genera en `app/build/outputs/apk/debug/app-debug.apk`.

## Estado del Conector MCP

La pantalla actual es una vista previa de la interfaz de conexión con cuenta. La autenticación real, el almacén de tokens y las herramientas MCP requieren el servicio backend.
