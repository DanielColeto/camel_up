<h1><img src="app_icon.ico" width="6%"/> CAMEL UP</h1>
El proyecto basado en el juego de mesa <a href="https://misutmeeple.com/2014/12/resena-camel-up/">Camel Up</a>.

<h3>Tabla de contenidos</h3>

- <a href="#Eclipse-Setup">Setup del entorno en Eclipse</a>

- <a href="#Creación-del-ejecutable">Creación del ejecutable</a>

- <a href="#Reglas-del-juego">Reglas del juego</a>

### Eclipse Setup
Setup para que el proyecto funcione correctamente en Eclipse
Entramos en configuración de Java Build Path

<img src="readme-images%2Fbuild-path.png" width="50%"/>

Añadimos las siguientes carpetas a traves de "Add folder"

<img src="readme-images%2Fsources.png" width="60%"/>

Para que funcione cargar/guardar partida necesitamos añadir gson

<img src="readme-images%2Fadd-jar.png" height="300"/><img src="readme-images%2Fgson.png" height="300"/>

Entrar a Run Configurations y seleccionar Java Application -> New Configuration

<img src="readme-images%2Frun-java.png" width="50%"/>

#### Tests (opcional)
La librería usada para los tests es JUnit

<img src="readme-images%2Fadd-libr.png" height="300"/><img src="readme-images%2Fjunit.png" height="300"/>

Entrar a Run Configurations y seleccionar JUnit -> New Configuration

Escoger la opcion "Run all tests..." y seleccionar el proyecto de Camel Up

<img src="readme-images%2Ftest-config.png" width="45%"/>

### Creación del ejecutable
Antes de empezar, tenemos que generar el archivo .jar (una especie de zip que recoge codigo java)

En Eclipse Abrir la ventana Export

<img src="readme-images%2Fjar-select.png" height="400"/><img src="readme-images%2Fjar-export.png" height="400"/>

#### Windows
Instalar Wix (para crear installer)
https://wixtoolset.org/docs/wix3/
1. Crear un directorio (ej. camel)
2. Dentro crear una carpeta _build_, a la cual se añade el .jar creado anteriormente
3. Copiar app_icon.ico a build
4. Estando en camel, guardamos los archivos necesarios del entorno java

`jlink --output minimal-jre --add-modules java.desktop,jdk.unsupported`
5. Estando en camel, creamos el ejecutable

`jpackage -t exe -n camelup --main-jar project-camelup_gp.jar -d out -i build --icon ./build/app_icon.ico --app-version 1.0 --runtime-image minimal-jre --win-shortcut --win-per-user-install`

#### MacOS
1. Crear un directorio (ej. camel)
2. Dentro crear una carpeta _build_, a la cual se añade el .jar creado anteriormente
3. Copiar camelup-icon.icns a build
4. Estando en camel, guardamos los archivos necesarios del entorno java

`jlink --output minimal-jre --add-modules java.desktop,jdk.unsupported`
5. Estando en camel, creamos el ejecutable

`jpackage -t dmg -n camelup --main-jar project-camelup_gp.jar -d ./out -i ./build --icon ./build/camelup-icon.icns --app-version 1.0 --runtime-image ./minimal-jre`


### Reglas del juego
Para entenderlo mejor, vamos a explicar el funcionamiento del juego:
El juego puede acoger a varios jugadores, siendo un número recomendable entre 3 y 6 jugadores. El **objetivo** de la partida es determinar **qué jugador ha acumulado más monedas** al final de la partida. Ahora bien, en qué consiste la partida.
**La partida** se trata de una carrera de camellos, un concepto que puede parecer extraño pero que es la "clave" del funcionamiento del mismo, que **acaba cuando un camello cruza la línea de meta.**
Además la carrera está dividida en etapas. Cada etapa finaliza cuando todos los camellos se hayan movido.
Para ganar monedas, los jugadores van a disponer de 4 posibles acciones que tomar:
- **Mover un camello** 
- **Apostar por etapa**
- **Apostar por partida**
- **Colocar una loseta de suelo**


Explicación de cada acción
-
`Mover un camello`
Elegir esta acción proporciona **1 moneda** y su efecto es que **mueve un camello aleatorio de los restantes entre 1 y 3 casillas.**

Una de las cosas más curiosas de este juego es que **los camellos se pueden apilar**. De esta manera, si hay dos camellos apilados y se mueve el de abajo, este se lleva consigo al camello de encima. Además siempre se considera que **el camello que está encima va primero** (importante para las apuestas).
Como hemos dicho anteriormente, **la etapa finaliza cuando todos los camellos se han movido**, por lo que si un camello ya se ha movido en una etapa ya no se puede volver a mover hasta la siguiente etapa.

`Apostar por etapa`
Apostar por etapa puede ser la acción más difícil de entender, aunque es bastante simple. 
Cada camello tiene 3 tarjetas para que puedas apostar por ellos. Al final de la etapa se revisan los resultados. Todas las tarjetas ofrecen:
- 1 moneda si el camello queda 2o 
- -1 moneda si queda 3o, 4o o 5o
En cambio, si el camello gana la etapa se premia al que haya elegido antes la tarjeta de apuesta por etapa de ese camello. Es decir:
	- **Primer jugador** que elige apostar por un camello en la etapa  -- **5** monedas
	- **Segundo** -- **3** monedas 
	- **Tercero** -- **2** monedas 

Cabe destacar que un jugador puede escoger dos tarjetas de apuesta por un mismo camello en una etapa si siguen disponibles.

`Apostar por partida`
En esta acción se puede apostar tanto por el ganador de la carrera como por el perdedor de la misma. Un mismo jugador no puede apostar a que gana y pierde el mismo camello. Estas apuestas serán secretas, dado que son las que más monedas otorgan.
Las recompensas también tienen que ver con quién ha apostado antes.
Si la **apuesta** es **fallida** *-1* **moneda**.
Si la apuesta es correcta se sigue un orden de recompensas: **8**, **6**, **5**, **4** y **3** monedas respectivamente.

`Loseta de suelo`
Esta acción permite al jugador colocar una loseta de suelo, o moverla de sitio. Cada vez que un camello pise la loseta de suelo, el jugador propietario de la misma recibe 1 moneda. Además la loseta tiene dos posibles efectos sobre los camellos que la pisan:
- Si la loseta está en su versión positiva, la loseta avanza una casilla los camellos que la pisan.
- Si está en su versión negativa, la loseta hace retroceder a los camellos una casilla. Además si en esta casilla destino ya hay camellos, los camellos que acaban de pisar la loseta se colocan abajo de la torre de camellos.

Puntuación de Etapa
-
Al final de cada etapa se hace un recuento de las monedas que gana cada jugador, acorde con sus apuestas de etapa.

Puntuación de Fin de Carrera
-
Al final de la carrera se hace un recuento de las monedas que gana cada jugador, acorde con sus apuestas de carrera.

Después de terminar de hacer todos los recuentos correspondientes, el **ganador** será aquel que haya acumulado **más monedas**, y si hay **varios con la misma cantidad**, se considera **empate**.
