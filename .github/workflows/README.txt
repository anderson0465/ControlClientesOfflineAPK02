CONTROL CLIENTES OFFLINE APK

Esta app Android funciona SIN INTERNET.

Funciones incluidas:
- Formulario desde celular.
- Fecha, vendedor, ruta y supervisor.
- Agregar varios clientes visitados.
- Cliente, ubicacion y comentario.
- Guardado local en SQLite dentro del celular.
- GPS del celular cuando este disponible.
- Listado de reportes guardados.
- Exportar reporte como PDF.
- Exportar reporte como imagen PNG.
- Formato de exportacion tipo hoja: CLIENTE | UBICACION | COMENTARIO.

OPCION 1 - GENERAR APK SIN ANDROID STUDIO EN TU PC:
1. Instalar Java JDK 17.
2. Instalar Gradle.
3. Instalar Android SDK Command-line Tools.
4. Configurar ANDROID_HOME apuntando al Android SDK.
5. Abrir la carpeta del proyecto.
6. Dar doble clic a GENERAR_APK.bat.
7. La APK quedara en:
   app\build\outputs\apk\debug\app-debug.apk

OPCION 2 - GENERAR APK SIN INSTALAR NADA PESADO EN LA PC:
1. Sube esta carpeta a GitHub.
2. En GitHub entra a Actions.
3. Ejecuta el workflow Generar APK Android.
4. Descarga el artifact ControlClientesOffline-debug-apk.

OPCION 3 - CON ANDROID STUDIO:
1. Abrir Android Studio.
2. File > Open.
3. Seleccionar esta carpeta: ControlClientesOfflineAPK.
4. Esperar que sincronice Gradle.
5. Build > Build Bundle(s) / APK(s) > Build APK(s).
6. La APK quedara en:
   app\build\outputs\apk\debug\app-debug.apk

INSTALACION EN CELULAR:
1. Copiar el APK al celular.
2. Activar instalar aplicaciones desconocidas.
3. Instalar.
4. Abrir Control Clientes Offline.

NOTA:
La app guarda todo en el celular. No necesita internet.
Si luego quieres sincronizar varios celulares con una oficina, se puede agregar una opcion de sincronizacion cuando haya internet.
