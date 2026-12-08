# Introducción a Ciencias de la Computación — Práctica 3

## 👥 Datos identificadores

* **Alumno:** Brandon Pérez Hernandez
* **Profesor:** Salvador López Mendoza
* **Ayudante:** Yanahí Demerio Torres
* **Ayudante de Laboratorio:** Rosa Victoria Villa Padilla
* **Fecha de Entrega:** 7 de diciembre de 2026

## Objetivo
El objetivo de esta práctica es que el alumno ejercite el trabajo con arreglos de objetos mediante la creación y manipulación de los mismos en el desarrollo de un problema cuya solución requiere un arreglo de objetos.

## 🛠️ Contenido de la Práctica

El proyecto se compone de un programa principal integrado por Mensaje.java y Contestadora.java dentro de la estructura BPerez/practica01/src/icc/

## Contestadora

## Descripción general
Programa que simula, de manera muy simple, una contestadora de teléfono con capacidad para 10 mensajes. Lo que debe hacer es guardar mensajes en ella, "leerlos" (es decir, mostrarlos) en el orden en que se reciben y marcarlos como borrados (cambiar escuchado a true).

## 1. Mensaje.java

## Descripción general
Programa para simular de manera muy simple una contestadora de telefono.

## Comportamiento
 La clase `Mensaje` incluye lo siguiente:
   - **(a)** El atributo de clase `contenido`, que es una cadena donde se guardará el contenido del mensaje.
   - **(b)** El atributo de clase `escuchado`, que es un booleano que nos indica si el mensaje ya fue escuchado o no.
   - **(c)** Método constructor que recibe el contenido de un mensaje y que deje el atributo `escuchado` en `false`.
   - **(d)** Los métodos constructores  necesarios.
   - **(e)** Los métodos inspectores o de acceso a los atributos mencionados.
   - **(f)** Los métodos modificadores a los atributos mencionados.
   - **(g)** El método `escuchar()`, este devolvuelve una cadena que contiene el cuerpo del mensaje y cambiar el valor del booleano `escuchado` a `true`.
   - **(h)** El método `fueEscuchado()`, este verifica el valor actual del booleano `escuchado`.


## 2. Contestadora.java

## Descripción general
Programa para ejecutar el programa de simular de manera muy simple una contestadora de telefono.

## Comportamiento

La clase `Contestadora` incluye los siguientes métodos:
   - **(a)** Un constructor por omisión, que crea una contestadora con capacidad para 10 mensajes.
   - **(b)** Un constructor que crea una contestadora con capacidad para los mensajes indicados en el parámetro.
   - **(c)** El método `agregarMensaje` que recibe un objeto `Mensaje` como parámetro y lo agregua a la contestadora en la primera casilla `i` que cumpla una de las siguientes dos cosas:
     - El mensaje almacenado en dicha casilla ya fue escuchado. Es decir, se cumple que: `mensaje[i].fueEscuchado() == true`
     - El mensaje almacenado en dicha casilla es nulo. Es decir, se cumple que: `mensaje[i] == null`

     En caso de que no haya ningún espacio disponible en la contestadora, el método deberá imprimir en pantalla:
     ```text
     La Contestadora está llena!
     ```
   - **(d)** El método `escucharMensaje()` para mostrar en pantalla el mensaje más reciente que se tenga en la contestadora y no se haya escuchado. En caso de que no haya mensajes sin escuchar deberá indicarlo. Para escuchar un mensaje, utiliza el método `mensaje.escuchar()` de la clase `Mensaje`; recuerda que después de ejecutar el método `escuchar()`, se cumplirá que `mensaje.fueEscuchado() == true`.
   - **(e)** El método `escucharMensajes()` para mostrar en pantalla los mensajes no nulos de la contestadora y que no hayan sido escuchados. Igual que con el método del punto anterior, utiliza el método `mensaje.escuchar()` de la clase `Mensaje` para escuchar cada mensaje. Al terminar de mostrar los mensajes deberá indicar la cantidad de mensajes leídos o, en caso de que la contestadora esté vacía, indicar que no hay ningún mensaje. Este método deberá producir resultados como los siguientes:
     - Para el caso en el que la contestadora no está vacía:
       ```text
       Mensaje 1: Hola, como has estado?
       Mensaje 2: Hablaba para saludarte, soy tu mami.
       Mensaje 3: Buenas tardes, me llamo Juan.
       3 mensaje (s) escuchados
       ```
     - Para el caso en el que la contestadora está vacía:
       ```text
       No hay mensajes
       ```
   - **(f)** Un método `main` con el funcionamiento de la contestadora. Al ejecutar la clase `Contestadora` se mostrara en pantalla algo similar a lo que se muestra a continuación:
     ```text
     >java Contestadora
     Contestadora
     1. Agregar mensaje
     2. Revisar mensaje reciente
     3. Revisar mensajes
     4. Salir
     Seleccione la opcion --> 3
     No hay Mensajes
     Contestadora
     1. Agregar mensaje
     2. Revisar mensaje reciente
     3. Revisar mensajes
     4. Salir
     Seleccione la opcion --> 1
     Introduce Mensaje --> Hola, muy Buenas Tardes.
     Contestadora
     1. Agregar mensaje
     2. Revisar mensaje reciente
     3. Revisar mensajes
     4. Salir
     Seleccione la opcion --> 1
     Introduce Mensaje --> Que tal, hablaba solamente para saludarte. Besos.
     Contestadora
     1. Agregar mensaje
     2. Revisar mensaje reciente
     3. Revisar mensajes
     4. Salir
     Seleccione la opcion --> 1
     Introduce Mensaje --> Saludos, te hablo luego.
     Contestadora
     1. Agregar mensaje
     2. Revisar mensaje reciente
     3. Revisar mensajes
     4. Salir
     Seleccione la opcion --> 1
     Introduce Mensaje --> Que tal.
     Contestadora
     1. Agregar mensaje
     2. Revisar mensaje reciente
     3. Revisar mensajes
     4. Salir
     Seleccione la opcion --> 3
     Mensaje 1: Hola, muy Buenas Tardes.
     Mensaje 2: Que tal, hablaba solamente para saludarte. Besos.
     Mensaje 3: Saludos, te hablo luego.
     Mensaje 4: Que tal.
     4 mensaje(s) escuchados
     Contestadora
     1. Agregar mensaje
     2. Revisar mensaje reciente
     3. Revisar mensajes
     4. Salir
     Seleccione la opcion --> 3
     No hay Mensajes
     Contestadora
     1. Agregar mensaje
     2. Revisar mensaje reciente
     3. Revisar mensajes
     4. Salir
     Seleccione la opcion --> 4
     ```
     
## 💻 Instrucciones de Compilación y Ejecución
Se puede compilar y ejecutar el programa desde la terminal usando cualquiera de las dos opciones siguientes:

- **Opción 1:** Ubicado en la carpeta raíz del proyecto (`practica03`)
  - 1) Compilar todos los archivos:
    ```bash
    javac src/icc/*.java
    ```
  - 2) Ejecutar la contestadora:
    ```bash
    java -cp src icc.Contestadora
    ```
- **Opción 2:** Ubicado dentro de la carpeta `src`
  - 1) Compilar todos los archivos:
    ```bash
    javac icc/*.java
    ```
  - 2) (Si se quiere compilar un archivo de forma individual, se puede usar: `javac icc/Mensaje.java` o `javac icc/Contestadora.java`)
  - 3) Ejecutar la contestadora:
    ```bash
    java icc.Contestadora
    ```

## 💻 Requisitos del Sistema e Instalación
* **Java SDK:** OpenJDK 25 o superior
* **Documentación:** Todo el código fuente está documentado siguiendo el estándar **Javadoc**.

*Facultad de Ciencias, UNAM — 2026*
