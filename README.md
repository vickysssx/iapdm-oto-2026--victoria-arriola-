# Registro de Empleados

App Android desarrollada en **Kotlin + Jetpack Compose** para el examen final de
"Introducción a la Programación para Dispositivos Móviles".

## Estructura del proyecto

```
app/src/main/java/com/iapdm/registroempleados/
├── MainActivity.kt                 -> Activity principal, ciclo de vida (onStart/onStop/onDestroy) y pantalla raíz
├── model/
│   └── Empleado.kt                 -> data class con los datos de un empleado
├── viewmodel/
│   └── EmpleadoViewModel.kt        -> Maneja el estado de la lista con mutableStateOf
└── ui/
    ├── theme/
    │   ├── Color.kt                -> Paleta de colores (claro/oscuro)
    │   ├── Theme.kt                -> RegistroEmpleadosTheme (light/dark automático)
    │   └── Type.kt                 -> Tipografía (Typography)
    └── components/
        ├── FormularioEmpleado.kt   -> Formulario de ingreso con validación básica
        ├── ListaEmpleados.kt       -> LazyColumn con la lista de empleados
        └── ItemEmpleado.kt         -> Card de cada empleado: nombre + LazyRow + botón eliminar
```

## Arquitectura

- El estado de la lista de empleados vive en `EmpleadoViewModel`, expuesto como
  `var empleados by mutableStateOf<List<Empleado>>(emptyList())`.
- Cada vez que se agrega o elimina un empleado, se reasigna la lista completa
  (`empleados = empleados + nuevo` / `empleados.filter { ... }`), lo que dispara
  la recomposición automática de Compose.
- `MainActivity` obtiene la instancia del ViewModel con `viewModel()`
  (de `androidx.lifecycle:lifecycle-viewmodel-compose`), por lo que sobrevive a
  cambios de configuración (ej. rotación de pantalla).

## Tema claro/oscuro

`RegistroEmpleadosTheme` (en `ui/theme/Theme.kt`) detecta automáticamente el modo
del sistema con `isSystemInDarkTheme()` y aplica la paleta correspondiente definida
en `Color.kt`. Si querés regenerar la paleta desde cero, usá
[Material Theme Builder](https://material-foundation.github.io/material-theme-builder/)
y reemplazá los valores en `Color.kt`.

## Ciclo de vida

`MainActivity` sobrescribe `onStart()`, `onStop()` y `onDestroy()`, registrando en
cada uno `Log.i(TAG, "nombreDelMetodo")`. Para verlos, corré la app y filtrá
Logcat por el tag `MainActivity`.

## Cómo ejecutar el proyecto

Este proyecto está pensado para **Android Studio Panda 2 | 2025.3.2** (AGP 9.x,
Kotlin Gradle Plugin 2.2+, JDK 17+). Incluye `settings.gradle.kts`,
`build.gradle.kts` raíz, `gradle.properties` y `gradle/wrapper/gradle-wrapper.properties`,
pero **no incluye `gradlew`, `gradlew.bat` ni `gradle-wrapper.jar`** (son archivos
binarios/generados que Android Studio crea automáticamente). Por eso hay dos
formas de arrancarlo, elegí la que prefieras:

### Opción A — Abrir esta carpeta directamente (más rápida)

1. Descomprimí el zip.
2. En Android Studio: **File > Open** y seleccioná la carpeta `RegistroEmpleados`.
3. Android Studio va a detectar que falta el Gradle Wrapper y te va a mostrar un
   aviso tipo *"Gradle wrapper is not found. Create Gradle Wrapper?"* (o similar,
   en la barra superior del editor / notificación). Aceptá esa opción: Android
   Studio genera `gradlew`, `gradlew.bat` y `gradle-wrapper.jar` automáticamente,
   usando la versión de Gradle indicada en `gradle-wrapper.properties` (8.9).
4. Si no aparece el aviso, andá a **File > Sync Project with Gradle Files** para
   forzarlo, o abrí la terminal integrada y ejecutá:
   ```
   gradle wrapper --gradle-version 8.9
   ```
   (usando el Gradle que trae instalado Android Studio en
   `%LOCALAPPDATA%\Android\Sdk` o configurando **Settings > Build Tools > Gradle >
   Use Gradle from: 'gradle-wrapper.properties' file**).
5. Sincronizá y ejecutá en un emulador o dispositivo.

### Opción B — Partir de un proyecto nuevo (más segura si la A falla)

1. Creá un proyecto nuevo con la plantilla **Empty Activity** (Compose), mismo
   `namespace`/`applicationId`: `com.iapdm.registroempleados`. Esto genera un
   wrapper 100% funcional y ajustado a tu instalación exacta de Android Studio.
2. Reemplazá `app/build.gradle.kts` por el de este repositorio (o agregá a mano
   la dependencia `androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7`).
3. Copiá las carpetas `model/`, `viewmodel/` y `ui/` dentro de
   `app/src/main/java/com/iapdm/registroempleados/`, reemplazando `MainActivity.kt`.
4. Sincronizá Gradle y ejecutá.

Si Android Studio sugiere actualizar AGP (Upgrade Assistant), aceptalo: el
código no depende de ninguna API específica de una versión de AGP en particular.

## Uso de la app

1. Completá los 5 campos del formulario y presioná **Agregar**.
2. El nuevo empleado aparece en la lista, debajo del formulario, con su nombre
   destacado y el resto de los datos en una fila desplazable horizontalmente.
3. Presioná **Eliminar** en cualquier ítem para sacarlo de la lista.
