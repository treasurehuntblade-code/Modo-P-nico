Modo Pánico

Aplicación Android de primeros auxilios que guía paso a paso en una emergencia, con instrucciones cortas e ilustraciones, pensada para usarse bajo estrés.

⚠️ Aviso importante: esta app es una guía de apoyo y no sustituye la atención médica profesional. En una emergencia real, llama al 911 de inmediato.

Características
10 emergencias con instrucciones paso a paso: Atragantamiento, Ataque cardíaco, Envenenamiento, Fractura, Heridas, Quemadura, Golpe de calor, Ataque de ansiedad, Picaduras de insectos y Golpe en la cabeza.
Instrucciones adaptadas por grupo de edad (Niños, Mujeres embarazadas, Jóvenes y adultos, Adultos mayores) en Atragantamiento, Ataque cardíaco y Envenenamiento.
Submenú por zona del cuerpo en Fractura: brazo o pierna, cabeza/cuello/espalda, costillas o cadera, y fractura expuesta.
Una ilustración por paso, para entender rápido sin tener que leer mucho.
Búsqueda por texto y por voz (en español de México), con palabras clave y sin distinguir acentos. Por ejemplo, escribir "infarto" muestra Ataque cardíaco.
Botón de llamada al 911 siempre visible: se mantiene presionado 1.5 segundos para abrir el marcador, y así evita llamadas accidentales.
Un solo paso a la vez, con botones grandes de Atrás / Siguiente / Terminar.
Capturas de pantalla

Agrega aquí tus capturas, por ejemplo en una carpeta screenshots/:

<p align="center">
  <img src="screenshots/principal.png" width="200" alt="Pantalla principal">
  <img src="screenshots/submenu.png" width="200" alt="Submenú">
  <img src="screenshots/instrucciones.png" width="200" alt="Instrucciones">
</p>
Cómo instalarla
Opción 1: Instalar el APK
Descarga el archivo app-debug.apk.
Ábrelo en tu celular Android.
Si te lo pide, permite instalar apps de origen desconocido.
Opción 2: Abrir el proyecto en Android Studio
Clona el repositorio:
bash
git clone https://github.com/ChrisLemar124/Modo-P-nico.git
Abre la carpeta en Android Studio (File → Open).
Espera a que termine la sincronización de Gradle.
Conecta un celular con depuración USB o inicia un emulador.
Pulsa Run ▶.

Si Android Studio marca errores de recursos, usa Build → Clean Project y vuelve a compilar.

Estructura del proyecto
Archivo	Función
MainActivity.java	Pantalla principal: lista de emergencias, búsqueda y voz
SubMenuActivity.java	Submenú de 4 opciones (edad o zona del cuerpo)
InstruccionesActivity.java	Muestra un paso a la vez con su imagen
PasosData.java	Textos e imágenes de todos los pasos
Emergencia.java	Modelo de emergencia y lógica de búsqueda
Boton911Helper.java	Botón 911 con progreso al mantener presionado
res/layout/	Diseños XML de cada pantalla
res/drawable/	Ilustraciones de botones, submenús y pasos