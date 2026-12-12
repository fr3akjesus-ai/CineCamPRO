# CineCam PRO · 0.3.0 (prototipo nativo)

Tercera implementación enfocada en el POCO X5 Pro 5G, con detección de capacidades para otros Android. No es un clon de Blackmagic Camera. No incluye red, anuncios, cuentas o marcas de agua. Android 10 o superior. Interfaz en español, horizontal.

**Estado:** código fuente, no APK compilada. En el entorno de creación no había SDK Android ni Gradle, y la red no permitió descargar dependencias. Se ejecutaron pruebas unitarias del zoom y análisis sintáctico de Java/XML; no se realizó compilación Android, prueba de dispositivo ni validación de grabación. Esta es una versión de prueba, no una cámara validada para un concierto irrepetible.

## Compilar e instalar

### Opción 1: Android Studio (Windows/macOS/Linux)
1. Extraer el ZIP en una carpeta. Abrir `CineCamPRO` (la carpeta que contiene `settings.gradle`) en Android Studio.
2. Instalar Android SDK Platform 35 y Build Tools 35.0.0 desde SDK Manager. Usar JDK 17 y Gradle 8.9 (Android Gradle Plugin 8.7.3). Como no hay wrapper incluido, seleccionar una distribución local de Gradle 8.9 en Settings > Build, Execution, Deployment > Build Tools > Gradle, o instalar Gradle 8.9 y ejecutar `gradle wrapper --gradle-version 8.9` desde esta carpeta. No cambiar de versión automáticamente sin revisar compatibilidad.
3. Sincronizar Gradle. Build > Generate App Bundles or APKs > Generate APKs (o ejecutar `gradle :app:assembleDebug`). El archivo se encontrará en `app/build/outputs/apk/debug/app-debug.apk`.
4. Transferirlo a tu POCO, permitir temporalmente instalación de apps desconocidas para el gestor de archivos e instalar. Revocar ese permiso después. La APK debug se firma con una clave de desarrollo; actualizaciones necesitan la misma clave o desinstalar la anterior. No publicar una APK debug como aplicación comercial.

### Opción 2: GitHub Actions (compilación en la nube)
1. Crear un repositorio propio, preferentemente privado. Extraer el ZIP y subir **el contenido** de CineCamPRO a la raíz del repositorio, conservando carpetas y `.github/workflows/build-apk.yml`. Se puede usar Git desde PC o crear los archivos mediante la interfaz web. No subir solamente el ZIP.
2. En la pestaña Actions, abrir «Compilar CineCam PRO» y pulsar Run workflow. También se activa con un push.
3. Una vez que el trabajo finalice correctamente, abrir el resultado y descargar el artefacto `CineCamPRO-0.3.0-APK`. Descomprimirlo para obtener `app-debug.apk` e instalarlo en el teléfono.
4. Si el trabajo falla, revisar el log. No hay garantía de compilación hasta ejecutarlo. GitHub requiere una cuenta y acceso a Actions; la firma debug de cada compilación en un runner nuevo puede ser diferente.

## Novedades 0.3.0 — interfaz y enfoque
- Estética negro grafito, tipografía compacta, detalles dorados, controles discretos, REC circular de 47 dp, barra lateral de 86 dp. Interfaz horizontal con más superficie libre para encuadre.
- Rueda de zoom circular real: arrastra alrededor del borde en sentido horario para acercar y antihorario para alejar. El giro modifica el objetivo de zoom de forma logarítmica; el motor interpola gradualmente hacia él, sin reconstruir la sesión ni detener REC. LENTO/NORMAL/RÁPIDO controla la velocidad. Pellizco y volumen siguen disponibles. La cifra muestra el zoom solicitado de forma progresiva, no una medición óptica; el diagnóstico conserva el zoom reportado por Android cuando está disponible.
- Toque breve selecciona una región AF si la cámara admite regiones. El enfoque continuo trabaja sobre esa zona (o AF puntual en cámaras sin modo continuo). Mantener pulsado solicita bloqueo AF en el punto. El botón inferior AF AUTO también solicita el bloqueo del punto seleccionado o centro. AF … significa pendiente; AF LOCK dorado significa que Android reportó FOCUSED_LOCKED; AF ! indica fallo, ausencia de confirmación o cambio de lente detectado. Los toques breves y largos se ignoran mientras esté bloqueado, incluso si falló; el usuario debe pulsar AF LOCK / AF ! / AF … para liberar y volver a seleccionar. El bloqueo manual MF también se libera con ese control. Se conserva durante ajustes EV y zoom; si es posible se congela la distancia reportada por el sensor, de lo contrario se conserva el bloqueo AF nativo y se solicita nuevamente al recrear una sesión (por ejemplo al comenzar REC). Cambiar de cámara o de perfil explícitamente reinicia el enfoque. El marcador en pantalla es una referencia geométrica aproximada, no un detector ni un rastreador de personas. El bloqueo de distancia no sigue a un artista que cambia de distancia y no garantiza nitidez con movimiento, cambios de lente, poca luz o zoom digital alto. En teléfonos con cámara lógica se advierte de cambios de lente cuando el firmware reporta el identificador físico.
- Control EV directo en barra inferior: desliza durante REC para ajustar compensación de exposición sin liberar AF. Al usarlo se selecciona exposición automática y se desactiva AE LOCK/ISO manual; no es ganancia ni brillo de pantalla. Si el rango EV no está disponible se deshabilita.
- Pruebas de matemáticas de zoom: límites, interpolación, cruce de ±π, reversibilidad y rotación básica del punto AF. Validación sintáctica Java mediante parser de JDK y XML mediante parser. No hay APK compilada, test instrumental ni test físico de AF, zoom, captura JPG o grabación en POCO.

### Prueba de aceptación en POCO X5 Pro
1. Compilar e instalar; iniciar a 1080p/30 H.264 y AUTO de estabilización. Verificar diagnóstico y tocar un sujeto visible con buen contraste.
2. Mantener pulsado; esperar AF LOCK dorado. Tocar un sujeto cercano distinto y después ajustar EV; comprobar que el foco no cambia. Si aparece AF !, desbloquear y repetir.
3. Iniciar REC con bloqueo; verificar que se conserva o vuelve a confirmar. Girar rueda hacia 2× y volver a 1×; probar velocidad lenta. Revisar el archivo grabado por saltos, búsqueda AF, pérdida de fotogramas y sincronía. Cambios de cámara óptica pueden alterar nitidez.
4. Pulsar JPG y GRID durante REC; desbloquear deliberadamente y enfocar un objeto nuevo; verificar MP4/JPG y ausencia de superposiciones en ellos.
5. Repetir en 720p, 1080p/60 y 4K/30 si se anuncian; medir temperatura y estabilidad en prueba prolongada antes de utilizar en un evento real.

## Novedades 0.2.0
- Interfaz oscura rediseñada: controles con bordes y respuesta táctil, temporizador monoespaciado, botón REC/STOP, medidor de audio por segmentos, botones JPG y GRID de acceso directo.
- Resolución y FPS separados: 720p (1280×720), 1080p (1920×1080) y 4K (3840×2160); 30/50/60 FPS más 24/25 si se anuncian. Los modos no anunciados se identifican como no disponibles. Si el rango AE no es fijo, se etiqueta objetivo variable. El cambio de resolución conserva los FPS si puede; en caso contrario selecciona 30 o el primer modo anunciado. No fuerza 50 ni 4K60.
- GRID cambia 3×3, 4×4 y desactivado, incluso durante REC. Conserva preferencia entre sesiones. La cuadrícula es una capa visual, no se graba.
- JPG captura el buffer real de la vista previa usando PixelCopy (no captura de pantalla), sin parar ni reconfigurar el grabador ni añadir streams. Guarda en Pictures/CineCamPRO con calidad JPEG 95, en un hilo de escritura separado. El tamaño del JPG aparece en el aviso de guardado. Prefiere 1920×1080 para modos 1080p/4K, 1280×720 para 720p; si el hardware no permite el preview alto, puede bajar a 720p u otro tamaño anunciado. **No produce fotos 4K ni de 108 MP por grabar en 4K**. Puede diferir ligeramente del encuadre del video por EIS, latencia o procesamiento del fabricante. No incluye la cuadrícula, temporizador ni botones. Una foto a la vez para reducir carga. La foto se puede tomar también antes de REC.
- Si una sesión con vista previa superior a 720p es rechazada, se intenta una vista previa inferior antes de comenzar REC; nunca se reinicia una grabación activa por pulsar JPG. La estabilidad y orientación del JPG aún requieren pruebas físicas.

## Uso y funciones del código
- Inicio en Full HD 30 cuando se anuncia; H.264, MP4, audio AAC 48 kHz mono; perfil Concierto desde Ajustes.
- Cámara2 filtra modos por tamaños MediaRecorder, duración mínima de cuadro, FPS AE y capacidad declarada del codificador. Esta selección no garantiza una combinación válida de streams. Si falla, elegir 1080p/30 H.264 o 720p/30; el diagnóstico conserva el error.
- Zoom logarítmico gradual con rueda circular, pellizco y volumen, tres velocidades. Rango leído del hardware. Camera2 zoom ratio en Android 11+ si disponible; crop digital en otros casos. La cámara lógica puede gestionar los cambios ópticos si su firmware los ofrece; no se fuerza un cambio de lente físico durante REC. Lentes traseros públicos seleccionables antes de REC. No hay superresolución ni recuperación de detalle por IA.
- Estabilización AUTO/EIS/OIS/OFF, elegida antes de grabar. AUTO solicita EIS para 1080p30 cuando disponible, OIS en otros modos si está disponible, o EIS si es la única opción. No combina indiscriminadamente EIS y OIS. La interfaz muestra los valores de CaptureResult, no una promesa de corrección. En Android, EIS a resolución/FPS superiores a 1080p30 puede no estar activa incluso si se solicita.
- Controles ISO+obturación manual si se anuncian, compensación EV, bloqueo AE, enfoque manual, balance de blancos por presets. La lectura ISO y obturación muestra datos del sensor. No hay Kelvin libre.
- H.264/H.265 según encoder, bitrate objetivo ajustable, perfiles Concierto/Deporte/Detalle. El códec puede modificar el bitrate efectivo; FPS real puede variar.
- Fuente CAMCORDER o UNPROCESSED si Android la anuncia. Medidor de pico aproximado de MediaRecorder durante REC y advertencia de picos cerca de 0 dBFS. No se controla ganancia física ni se repara clipping de origen; no hay limitador ni pistas estéreo independientes.
- Los videos se publican en `Movies/CineCamPRO` al detener REC correctamente. La app mantiene pantalla encendida. Sale de la sesión y finaliza el archivo al pasar a segundo plano. No es un servicio de grabación en background. Un cierre forzado o caída puede perder el clip; no hay segmentación automática ni recuperación de archivos interrumpidos.
- Ajustes > Diagnóstico permite copiar modelo, Android, modos candidatos, zoom, EIS/OIS, cámaras físicas, controles y errores.

## Protocolo de validación en el POCO (antes de un evento)
1. Instalar APK, otorgar permisos, abrir cámara. Copiar diagnóstico y conservarlo.
2. 1080p30 H.264: grabar 30–60 s, parar, reproducir MP4 en galería; confirmar audio, orientación, enfoque y sincronía. Si falla, reportar diagnóstico.
3. Con EIS AUTO, grabar caminando y hacer paneo lento; repetir OFF para comparar. Durante REC confirmar si se muestra EIS. La etiqueta indica metadata, no magnitud de corrección.
4. Repetir 1×→2×→máximo→1×, a cada velocidad; comprobar estabilidad, fluidez y nitidez. Evitar zoom muy alto para grabación importante.
5. Probar 720p30, 4K30, luego 1080p50/60 si aparecen. En cada modo, pulsar GRID varias veces y JPG durante REC, comprobar que el contador sigue y que el MP4 no tiene saltos, verificar dimensiones y orientación del JPG en Pictures/CineCamPRO. Probar 10 capturas espaciadas durante una grabación larga. Confirmar el estado EIS durante REC y reproducir. Comparar H.264 y H.265 por separado.
6. Probar iluminación fuerte y volumen alto, mirar medidor; confirmar que el archivo no suene distorsionado. No considerar pico digital bajo como garantía de micrófono no saturado.
7. Grabar 10 min, luego 40–60 min con espacio y batería suficientes. Revisar temperatura, tamaño, audio, cuadros perdidos, sincronía y reproducción completa. No utilizar por primera vez en un concierto real.
8. Compartir diagnóstico y descripción de fallos para ajustar perfiles y firmware específicos.

## Pendiente de versiones posteriores
Estabilización propia por giroscopio/visión y posprocesamiento, horizonte, trípode virtual, seguimiento IA, zoom por superresolución, LUT/LOG, histograma, zebras, focus peaking, control Kelvin, ganancia/limitador, grabación segmentada y vertical. No están implementados en 0.2.0. La estabilización incluida es nativa, no un algoritmo propio. El objetivo de compatibilidad total requiere pruebas físicas y ajustes.

## Pruebas ejecutadas
`bash tests/run.sh` (requiere javac): extremos de zoom, mapeo inverso y progresión sin sobrepasar objetivos. XML parseado correctamente; fuente Java analizada sintácticamente con JavacTask sin resolver tipos Android. No se ejecutó `assembleDebug`.

Referencias técnicas: https://developer.android.com/reference/android/view/PixelCopy ; https://developer.android.com/reference/android/hardware/camera2/CaptureRequest ; https://developer.android.com/reference/android/media/MediaRecorder
