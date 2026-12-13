# Changelog / Historial de cambios

All notable changes are documented here in reverse chronological order.
Todos los cambios relevantes se documentan aquí, de la versión más reciente a la más antigua.

## v1.5-beta.13 — 2026-12-13

### English

- Ultra Performance: lightweight on-demand profile for low-RAM devices, with explicit app selection, memory/storage readings, optional sync pause and own-cache cleanup.
- Optional ADB-granted WRITE_SECURE_SETTINGS access for three animation scales at 0.5×, with original values saved before writes and verified restoration in Balanced.
- No automatic app selection in Ultra Performance; excludes known sensitive apps, system apps, launcher and keyboard. Cleanup requests remain subject to Android limitations.
- Reports observed RAM variation, not a guaranteed speed increase. No root, Shizuku, additional libraries or new persistent services. Advanced force-stop, debloater, ART, background restrictions and resolution changes remain pending.

### Español

- Ultra Performance: perfil ligero bajo demanda para dispositivos con poca RAM, selección explícita de aplicaciones, lecturas de memoria y almacenamiento, pausa opcional de sincronización y limpieza de caché propia.
- Autorización opcional WRITE_SECURE_SETTINGS mediante ADB para las tres escalas de animación a 0,5×, con respaldo previo y restauración verificada mediante Equilibrio.
- Sin selección automática en Ultra Performance; excluye aplicaciones sensibles conocidas, apps del sistema, inicio y teclado. Las solicitudes de cierre dependen de Android.
- Reporta la variación observada de RAM, no una mejora garantizada. Sin root, Shizuku, bibliotecas adicionales ni servicios permanentes nuevos. Cierre forzado avanzado, debloater, ART, restricciones de segundo plano y resolución quedan pendientes.

Physical testing pending / Pruebas físicas pendientes.

## v1.5-beta.12 — 2026-12-13

### English

- Improved SoC identification using Android's SoC, hardware, board, device and product identifiers, including Exynos 7570 and MSM8917 aliases.
- Verified model-reference fallback for Samsung SM-J260F/G/M/Y when chip identifiers cannot identify the SoC. Distinguishes a model reference from direct identification.
- No advanced Pulse features, additional permissions or dependencies.

### Español

- Identificación del SoC mejorada mediante códigos de chip, hardware, placa, dispositivo y producto, incluyendo alias de Exynos 7570 y MSM8917.
- Referencia de modelo para Samsung SM-J260F/G/M/Y cuando no se puede identificar el chip directamente, con fuente de identificación visible.
- Sin funciones avanzadas de Pulse, permisos ni dependencias adicionales.

Physical testing pending / Pruebas físicas pendientes.

## v1.5-beta.11 — 2026-12-12

### English

**Improved**
- Offline commercial processor name resolution across multiple chipset manufacturers, with known aliases and selected verified device matches for ambiguous identifiers.
- MT6878 is resolved to Dimensity 7300 on confirmed Moto G86/G86 Power models; shared identifiers otherwise display a family rather than an invented exact variant.
- Raw chip codes are retained, duplicate identifiers removed, and CPU facts use the same resolver.
- Consistent spacing between cards, buttons and device summary rows; unified back button in device details.

### Español

**Mejorado**
- Identificación local de nombres comerciales de procesadores de distintos fabricantes, mediante equivalencias y coincidencias verificadas para determinados códigos compartidos.
- MT6878 se identifica como Dimensity 7300 en los modelos Moto G86/G86 Power correspondientes; en otros equipos con códigos compartidos se indica la familia en lugar de inventar la variante exacta.
- Se conservan los códigos originales, se eliminan identificadores duplicados y se usa el mismo resolvedor en las curiosidades de CPU.
- Separación uniforme entre tarjetas, botones y filas de resumen; botón de retroceso unificado en detalles del dispositivo.

**Limitations / Limitaciones**
- The offline chipset reference is not exhaustive. Unknown commercial names are explicitly unavailable. Physical testing pending.
- El catálogo local de chips no es exhaustivo. Los nombres comerciales desconocidos se indican como no disponibles. Pruebas físicas pendientes.

## v1.5-beta.10 — 2026-12-12

### English

**Changed**
- Universal device-specific facts generated from the installed device's detected hardware and software, without hardcoded model-specific facts.
- Prioritize randomly selected detected-device facts in each relevant section; contextual general facts are a fallback if a different personalized fact is unavailable.
- Camera facts are generated from the reported JPEG resolution, aperture and video output size.
- All brands and models use the same detection logic. Unknown specifications are not guessed. No additional permissions or internet access.

### Español

**Cambios**
- Curiosidades universales generadas automáticamente a partir del hardware y software detectados en el dispositivo donde se instala la aplicación, sin datos curiosos predefinidos por modelo.
- Se prioriza un dato aleatorio del equipo en cada apartado correspondiente; se usan datos generales del tema si no hay otra curiosidad personalizada disponible.
- Curiosidades de cámara generadas a partir de la resolución JPEG, apertura y tamaño de salida de video reportados.
- Todas las marcas y modelos utilizan la misma lógica de detección. Sin inventar especificaciones desconocidas, permisos adicionales ni acceso a internet.

Physical testing pending / Pruebas físicas pendientes.

## v1.5-beta.9 — 2026-12-12

### English

**Added**
- Initial device-specific facts generated from detected hardware on all supported models, plus manually written examples for two models. Superseded by universal generation in Beta 10.
- Personalized facts are prioritized in relevant sections and mixed with general facts, without consecutive repeats.
- Unknown or unavailable specifications are not guessed. No personal identifiers, network requests or new permissions.

**Fixed**
- Camera list sorting compatibility with Android 6 (API 23).

### Español

**Añadido**
- Primera implementación de curiosidades generadas por hardware detectado en todos los modelos compatibles, con ejemplos adicionales escritos para dos modelos. Sustituida por la generación universal de Beta 10.
- Se priorizan los datos del equipo y se combinan con curiosidades generales del apartado, sin repetir consecutivamente.
- No se inventan especificaciones desconocidas. Sin identificadores personales, consultas a internet ni nuevos permisos.

**Corregido**
- Compatibilidad de ordenación de cámaras con Android 6 (API 23).

Physical testing pending / Pruebas físicas pendientes.

## v1.5-beta.8 — 2026-12-12

### English

**Added**
- Device camera specifications for front, rear and additional exposed cameras: reported sensor and JPEG resolution, aperture, focal length, flash, focus and maximum video output size.
- Expanded contextual fact library to 67 bilingual facts, with a separate collection for each supported section including cameras and maintenance.
- No camera permission or image capture; unavailable metadata is explicitly labeled.

### Español

**Añadido**
- Especificaciones de cámaras frontales, traseras y adicionales expuestas por Android: resolución del sensor y JPEG, apertura, distancia focal, flash, enfoque y tamaño máximo de salida de video.
- Biblioteca de 67 datos curiosos bilingües, separados por apartado, incluidos cámaras y mantenimiento.
- Sin permiso de cámara ni captura de imágenes; se indica cuando un dato no está disponible.

**Limitations / Limitaciones**
- Some cameras and metadata may be hidden by the manufacturer. Video output size does not guarantee recording modes. Physical tests pending.
- El fabricante puede ocultar cámaras y metadatos. El tamaño de salida de video no garantiza los modos de grabación. Pruebas físicas pendientes.

## v1.5-beta.7 — 2026-12-12

### English

**Added**
- Contextual Useful tips cards with bulleted lists in six maintenance and settings sections.
- One random Did you know? fact on opening or refreshing Home or any device details category. No immediate repeat during the activity lifetime.
- 19 tips and 29 facts translated into Spanish and English.

### Español

**Añadido**
- Tarjetas de Consejos útiles con listas en seis apartados de mantenimiento y configuración.
- Un dato curioso aleatorio al abrir o actualizar Inicio o cualquier categoría de detalles del equipo, sin repetición inmediata mientras siga viva la actividad.
- 19 consejos y 29 datos curiosos en español e inglés.

No new permissions, internet requests or background services / Sin nuevos permisos, solicitudes de internet ni servicios en segundo plano. Physical tests pending / Pruebas físicas pendientes.

## v1.5-beta.6 — 2026-12-12

### English

**Added**
- Six-step Battery Health measurement guide in the app.
- Charge counter and charger availability, manual refresh, elapsed time and charge gain progress.
- Session readiness and explanations for missing requirements or inconsistent readings.

### Español

**Añadido**
- Guía de seis pasos para medir la salud de batería.
- Estado del contador y cargador, actualización manual, tiempo transcurrido y progreso de carga.
- Indicaciones de sesión lista, requisitos pendientes o lecturas inconsistentes.

No background monitoring or new permissions / Sin monitorización en segundo plano ni nuevos permisos. Physical tests pending / Pruebas físicas pendientes.

## v1.5-beta.5 — 2026-12-12

### English

**Added**
- Battery health percentage, original and estimated maximum capacity in mAh, remaining charge, estimation method and confidence.
- Driver readings, preliminary charge-counter estimate and median of up to 12 manually recorded charging sessions.
- Model-specific typical capacity lookup and manual override.
- Start/finish/cancel charging measurement and clear local measurement history.

**Limitations**
- Charge counter and driver data depend on device support. Session measurements require at least 20 percentage points of uninterrupted charging and 10 minutes, confirmed by the user. No background monitoring or new permissions. Estimates are not factory-calibrated. Physical tests pending.

### Español

**Añadido**
- Porcentaje de salud de batería, capacidad original y máxima estimada en mAh, carga restante, método y confianza.
- Lecturas del controlador, estimación preliminar con contador de carga y mediana de hasta 12 sesiones registradas manualmente.
- Capacidad típica de modelos conocidos y opción de editarla manualmente.
- Iniciar/finalizar/cancelar mediciones y borrar historial local.

**Limitaciones**
- Los datos dependen del dispositivo. Las sesiones requieren al menos 20 puntos porcentuales de carga continua y 10 minutos, confirmados por el usuario. Sin monitorización en segundo plano ni nuevos permisos. Estimaciones no calibradas de fábrica. Pruebas físicas pendientes.

## v1.5-beta.4 — 2026-12-12

### English

**Changed**
- Minimal two-tone launcher mark and silent widget refresh after RAM action; no popup or inline cleanup message.
- Back history for nested screens; rescans when returning to file results.
- Battery health condition and estimated capacity ratio only when full/design readings are accessible.
- Profiles report verified brightness, screen timeout and optional auto-sync changes, with restoration of saved values. Performance requests background cleanup and clears own cache. Display authorization continues the selected profile on return. Auto-sync pause is opt-in and may delay updates.
- Ported light/dark themes and Performance, Balanced and Battery life profiles to J2 Core.

**Limitations**
- No guaranteed RAM/performance gain, no forced system battery saver or CPU clock changes; capacity health may be unavailable. Physical-device tests pending.

### Español

**Cambios**
- Icono de lanzamiento minimalista de dos tonos y widget silencioso tras liberar RAM; sin mensajes emergentes ni texto adicional.
- Historial de retroceso en pantallas anidadas; se vuelve a analizar la carpeta al regresar a resultados.
- Estado de salud de batería y relación de capacidad estimada solo cuando el controlador informa ambas capacidades.
- Perfiles con resultado verificable de brillo, tiempo de pantalla y sincronización opcional, con restauración de valores guardados. Rendimiento solicita cierre de procesos y limpia caché propia. El perfil continúa al volver de autorizar ajustes. Pausar sincronización es opcional y puede retrasar actualizaciones.
- Se incorporan temas claro/oscuro y perfiles Rendimiento, Equilibrio y Autonomía al J2 Core.

**Limitaciones**
- No se garantiza ganar RAM o rendimiento; no se fuerza el ahorro del sistema ni se cambia la frecuencia de CPU. La salud de capacidad puede no estar disponible. Pruebas físicas pendientes.

## v1.5-beta.3 — 2026-12-12

### English

**Changed**
- Minimal line icons and transparent icon-first widget; shorter metric labels and rounded translucent RAM action.
- Select all and clear all in RAM app selection, widget settings and displayed deletable files. Confirmation remains required for deletion.
- Decimal GB, MB and KB rather than GiB/MiB/KiB.

- APK signature and minimum SDK checked by CI; downloadable SHA-256 checksum. Installation on J2 Core is not yet verified; debug-signature conflict is possible.

### Español

**Cambios**
- Iconos lineales minimalistas y widget transparente con menos texto y botón de RAM translúcido.
- Seleccionar todo y deseleccionar todo en selección de apps, configuración del widget y archivos eliminables visibles. Se conserva la confirmación antes de borrar.
- Unidades decimales GB, MB y KB.

- Verificación de firma y SDK mínimo en CI, con suma SHA-256 descargable. Instalación física en J2 Core pendiente; posible conflicto de firma de desarrollo.

## v1.5-beta.2 — 2026-12-12

### English

**Changed**
- Fixed bottom navigation with native line icons for Home, Clean, Device and Settings.
- Circular RAM usage indicator, clearer primary action and quick-action rows.
- Rounded cards, improved typography, spacing, touch feedback and grouped settings.
- Refined hardware detail rows and widget typography.
- Retained previous functionality, accent colors and language choices. No new runtime dependencies or permissions.

### Español

**Cambios**
- Navegación inferior fija con iconos lineales nativos para Inicio, Limpieza, Equipo y Ajustes.
- Indicador circular de uso de RAM, acción principal destacada y accesos rápidos.
- Tarjetas redondeadas, mejor tipografía, espaciado, respuesta táctil y ajustes agrupados.
- Detalles de hardware y tipografía del widget más claros.
- Se conservan las funciones, colores e idiomas anteriores. Sin nuevas dependencias ni permisos.

Physical device testing pending / Pruebas físicas pendientes.

## v1.5-beta.1 — 2026-12-12

### English

**Changed**
- Reorganized app into Home, Clean, Device and Settings, with direct RAM cleanup and clearer cards.
- Smaller, resizable widget with centered content, simplified RemoteViews and rounded action; RAM-only summary.
- One-tap cleanup on Android 6–13 where supported by the APK; automatic non-system app targeting unless a custom list is saved. Exclusions are best-effort, not a guarantee. Android 14+ still opens management.
- Show before/after available RAM and number of requests in the widget; report failures instead of silently ignoring them.
- Recognize SDM450 as Qualcomm Snapdragon 450 and known Exynos 7570 identifiers. Preserve raw SoC code; label Android ABIs and binary memory units accurately.

**Known limitations**
- Android controls actual process termination; no guaranteed RAM gain. Closing processes can interrupt work or notifications. Widget size depends on launcher. Physical verification of this beta is pending.

### Español

**Cambios**
- Navegación organizada en Inicio, Limpieza, Equipo y Ajustes, con acción directa de RAM y tarjetas más claras.
- Widget más pequeño, redimensionable, con contenido centrado y acción redondeada; resumen de RAM.
- Limpieza con un toque en Android anterior a 14 según compatibilidad del APK, con selección automática de apps de usuario o lista personalizada. Las exclusiones son aproximadas. Android 14+ abre gestión.
- Resultado con RAM disponible antes y después y número de solicitudes; se informa si falla.
- Reconocimiento de SDM450 como Qualcomm Snapdragon 450 y códigos conocidos de Exynos 7570. Se conserva el identificador y se distinguen ABI de Android y unidades binarias.

**Limitaciones**
- Android decide qué procesos cierra; no se garantiza liberar RAM. Puede interrumpir trabajo o notificaciones. El tamaño depende del launcher. Pruebas físicas de esta beta pendientes.

## v1.4-beta.2 — 2026-12-12

### English

**Changed**
- Replaced the lightning bolt launcher icon with a rounded mint-green microchip with performance bars.
- Adaptive launcher icon for Android 8.0+ with a rounded vector fallback for older supported launchers.
- Existing functionality and Android requirements are unchanged.

### Español

**Cambios**
- Se reemplazó el icono de rayo por un microchip verde menta redondeado con barras de rendimiento.
- Icono adaptativo desde Android 8.0 y alternativa vectorial redondeada para launchers antiguos compatibles.
- Se mantienen las funciones y los requisitos de Android.

## v1.4-beta.1 — 2026-12-12

### English

**Added**
- Eight accent colors (blue, green, red, purple, pink, orange, yellow and gray) and restore-original option.
- Persistent local color preference applied to buttons, indicators, checkboxes and widget text/action.

**Changed**
- Widget progress uses the selected accent on Android 12+ and a neutral fallback on older versions.
- Bilingual README now lists intended device models and minimum Android requirements, distinguishing intended compatibility from verified testing.

### Español

**Añadido**
- Ocho colores de acento (azul, verde, rojo, morado, rosa, naranja, amarillo y gris) y restauración del color original.
- Preferencia local persistente para botones, indicadores, casillas de selección y texto/acción del widget.

**Cambios**
- La barra del widget usa el acento en Android 12 o superior y un color neutro en versiones anteriores.
- README bilingüe con modelos objetivo y versiones mínimas de Android, distinguiendo compatibilidad prevista de pruebas verificadas.

## v1.3-beta.1 — 2026-12-12

### English

**Added**
- Home-screen widget showing used RAM, usage percentage, a refresh button and a RAM action.
- Optional saved selection of non-system apps for one-tap background-process cleanup on Android 8.1–13.
- Interactive My device dashboard: six summary cards open separate CPU/GPU, RAM, storage, battery, display and system details.
- Direct maintenance shortcuts from RAM, storage and battery details.

**Changed**
- Widget text follows the app's language preference.
- Widget readings refresh manually, on app entry and approximately every 30 minutes when Android schedules an update; no permanent service.
- On Android 14+, the RAM action opens management rather than closing other apps.

### Español

**Añadido**
- Widget de inicio con RAM utilizada, porcentaje, botón de actualización y acción de RAM.
- Selección guardada opcional de aplicaciones no pertenecientes al sistema para solicitar el cierre de procesos en segundo plano con un toque, en Android 8.1–13.
- Panel Mi dispositivo con seis tarjetas interactivas que abren detalles de CPU/GPU, RAM, almacenamiento, batería, pantalla y sistema.
- Accesos a mantenimiento desde los detalles de RAM, almacenamiento y batería.

**Cambios**
- El texto del widget sigue el idioma de la aplicación.
- Actualización manual, al abrir la app y aproximadamente cada 30 minutos según la programación de Android; sin servicio permanente.
- En Android 14 o superior, la acción de RAM abre la gestión en vez de cerrar otras aplicaciones.

## v1.2-beta.1 — 2026-12-12

### English

**Added**
- Spanish and English interface, with system-language mode and a locally saved manual preference.
- My device hardware and system dashboard: CPU/SoC, GPU renderer, OpenGL ES, available CPU cores and readable maximum frequencies, supported architectures, RAM, storage, battery, display, Android version and security patch.
- Battery current, voltage and reported charge cycles where supported.

**Changed**
- Unavailable or restricted hardware readings are labeled instead of estimated or invented. Values are snapshots.

### Español

**Añadido**
- Interfaz en español e inglés, con opción de seguir el idioma del sistema y guardar una preferencia manual.
- Panel Mi dispositivo: CPU/SoC, renderizador GPU, OpenGL ES, núcleos disponibles, frecuencias máximas legibles, arquitecturas, RAM, almacenamiento, batería, pantalla, versión de Android y parche de seguridad.
- Corriente, voltaje y ciclos de batería cuando el equipo los informa.

**Cambios**
- Se indican los datos de hardware no disponibles o restringidos. Las lecturas son instantáneas.

## v1.1-beta.1 — 2026-12-12

### English

**Added**
- Select non-system apps to request background-process cleanup on Android 8.1–13, with available RAM readings before and after.
- Scan selected folders for APK installers, possible temporary files and large files; preview and confirm bulk deletion.
- Optional local usage access to measure other apps' cache, with links to manual cache clearing in system settings.
- Clear the optimizer's own cache and report deleted file sizes.

**Changed**
- Added active maintenance tools alongside diagnostics. Android can ignore cleanup requests or restart apps; RAM changes do not prove better performance.
- Android 14+ uses manual RAM management.

### Español

**Añadido**
- Selección de apps no pertenecientes al sistema para solicitar el cierre de procesos secundarios en Android 8.1–13, con mediciones de RAM disponible antes y después.
- Búsqueda en carpetas seleccionadas de APK, posibles temporales y archivos pesados, con revisión y eliminación múltiple confirmada.
- Acceso de uso opcional para medir caché de otras apps y abrir los ajustes para limpiarla manualmente.
- Limpieza de caché propia y reporte del tamaño de los archivos eliminados.

**Cambios**
- Herramientas de mantenimiento activo junto con el diagnóstico. Android puede ignorar solicitudes o reiniciar apps; la variación de RAM no demuestra una mejora de rendimiento.
- Android 14+ ofrece gestión manual de RAM.

## v1.0-beta.1 — 2026-12-12

### English

**Added**
- Initial public test APK for Android 8.1 or newer.
- RAM, storage, battery level and battery temperature diagnostics.
- Installed app list with APK sizes and links to system settings.
- Large-file scanning and confirmed individual deletion in selected folders.
- Guided storage, battery and animation settings.
- No root, ads, mandatory Internet or persistent background services.

### Español

**Añadido**
- Primer APK público de prueba para Android 8.1 o superior.
- Diagnóstico de RAM, almacenamiento, carga y temperatura de batería.
- Lista de aplicaciones con tamaño del APK y enlaces a los ajustes del sistema.
- Búsqueda de archivos grandes y eliminación individual confirmada en carpetas seleccionadas.
- Ajustes guiados de almacenamiento, batería y animaciones.
- Sin root, publicidad, internet obligatorio ni servicios permanentes.

## Notes / Notas

These are debug-signed test builds. Device compatibility and performance require physical testing. A different signing key may require uninstalling the previous beta. The optimizer cannot directly erase other apps' cache or change CPU settings without privileged access.

Son versiones de prueba con firma de desarrollo. La compatibilidad y el rendimiento requieren pruebas físicas. Si cambia la firma, puede ser necesario desinstalar la beta anterior. El optimizador no puede borrar directamente la caché de otras apps ni cambiar ajustes de CPU sin acceso privilegiado.

Developed with ChatGPT (GPT-6.2 by OpenAI).
