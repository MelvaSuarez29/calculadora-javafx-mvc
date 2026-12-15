<div align="center">
  <h1 style="border-bottom: none; margin-bottom: 0;">Escuela Politécnica Nacional - EPN</h1>
  <h2 style="border-bottom: none; margin-top: 0; margin-bottom: 0;">Escuela de Formación de Tecnólogos - ESFOT</h2>
  <h3 style="margin-top: 10px;">Calculadora JavaFX</h3>
</div>

> **Estudiante:** Melva Patricia Suarez C.  
> **Asignatura:** Programación Orientada a Objetos  
> **Lenguaje:** Java (JDK 21 o superior · probado en JDK 21)  
> **Tecnologías:** Java · JavaFX · Maven · IntelliJ IDEA


## 📋 Tabla de contenido

1. [Descripción](#-descripción)
2. [Funcionalidades](#-funcionalidades)
3. [Tecnologías](#-tecnologías)
4. [Estructura del proyecto](#-estructura-del-proyecto)
5. [Descripción de los archivos](#-descripción-de-los-archivos)
6. [Requisitos previos](#-requisitos-previos)
7. [Instalación y ejecución](#-instalación-y-ejecución)
8. [Cómo funciona](#-cómo-funciona)
9. [Evidencias de ejecución y pruebas](#-evidencias-de-ejecución-y-pruebas)


## 📖 Descripción

Aplicación de escritorio con interfaz gráfica que permite realizar operaciones aritméticas básicas con números enteros y decimales. La interfaz se construye por código con un `GridPane` de botones y un `TextField` como pantalla.

La verificación del funcionamiento se documenta con capturas de pantalla en la carpeta [`evidencias/`](#-evidencias-de-ejecución-y-pruebas).

> **Nota sobre MVC:** el nombre del repositorio hace referencia al patrón **Modelo-Vista-Controlador (MVC)**, que es el objetivo del proyecto. 
> En esta versión la interfaz y la lógica de la calculadora se mantiene en la clase `HelloApplication`; 
> `HelloController` y `hello-view.fxml` son archivos de la plantilla de JavaFX y aún no se utilizan.

## ✨ Funcionalidades

- Suma (`+`), resta (`-`), multiplicación (`*`) y división (`/`).
- Entrada de dígitos del 0 al 9.
- **Punto decimal (`.`)**: permite ingresar números como `3.14`; evita ingresar dos puntos en el mismo número y muestra `0.` si se pulsa al iniciar un número.
- **Reinicio automático tras `=`**: después de mostrar un resultado, el siguiente dígito inicia un número nuevo en lugar de agregarse al resultado.
- Botón `C` para reiniciar la pantalla y el estado.
- Protección ante división por cero (devuelve `0.0`).
- Pantalla de solo lectura alineada a la derecha.
- Botón `0` ampliado que ocupa toda la fila inferior.

## 🛠 Tecnologías

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 21 | Lenguaje y compilación |
| JavaFX (`controls`, `fxml`) | 21.0.6 | Interfaz gráfica |
| Maven | 3.8.5 (wrapper) | Gestión de dependencias y build |
| `javafx-maven-plugin` | 0.0.8 | Ejecución con `javafx:run` |
| `maven-compiler-plugin` | 3.13.0 | Compilación |
| IntelliJ IDEA | 2026.2.5 | Entorno de desarrollo |

## 🗂 Estructura del proyecto

```text
calculadora-javafx-mvc/
├── .mvn/
│   └── wrapper/
│       ├── maven-wrapper.jar
│       └── maven-wrapper.properties
├── evidencias/
│   ├── 01-ejecucion-inicial.png
│   ├── 02-suma.png
│   ├── 03-resta.png
│   ├── 04-multiplicacion.png
│   ├── 05-division.png
│   ├── 06-division-por-cero.png
│   ├── 07-decimales.png
│   ├── 08-doble-punto.png
│   ├── 09-boton-limpiar.png
│   ├── 10-nuevo-numero-tras-resultado.png
│   └── 11-igual-sin-operador.png
├── src/
│   └── main/
│       ├── java/
│       │   ├── module-info.java
│       │   └── ec/edu/epn/calculadorafx/
│       │       ├── HelloApplication.java
│       │       ├── HelloController.java
│       │       └── Launcher.java
│       └── resources/
│           └── ec/edu/epn/calculadorafx/
│               └── hello-view.fxml
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 📄 Descripción de los archivos

| Archivo / carpeta | Descripción |
|---|---|
| `HelloApplication.java` | Clase principal (`extends Application`). Construye la interfaz por código (pantalla + cuadrícula de botones) y contiene la lógica de la calculadora en el método `presionar()`. |
| `Launcher.java` | Punto de entrada alterno que invoca a `HelloApplication`. Útil para ejecutar el proyecto empaquetado sin errores de módulos. |
| `HelloController.java` | Controlador generado por la plantilla de JavaFX. Por ahora **no está conectado** a la calculadora. |
| `hello-view.fxml` | Vista FXML de la plantilla. Por ahora **no se carga** en la aplicación. |
| `module-info.java` | Descriptor del módulo `ec.edu.epn.calculadorafx`; requiere `javafx.controls` y `javafx.fxml`. |
| `pom.xml` | Dependencias, versión de Java y configuración del plugin de JavaFX. |
| `mvnw` / `mvnw.cmd` | Maven Wrapper para compilar sin instalar Maven. |
| `evidencias/` | Capturas de pantalla de la ejecución y de las pruebas manuales realizadas. |

## ✅ Requisitos previos

- **JDK 21** o superior (`java -version`).
- **Git** para clonar el repositorio.
- No es necesario instalar Maven: el proyecto incluye el *wrapper*.

## 🚀 Instalación y ejecución

**1. Clonar el repositorio**

```bash
git clone https://github.com/MelvaSuarez29/calculadora-javafx-mvc.git
cd calculadora-javafx-mvc
```

**2. Ejecutar con Maven Wrapper**

```bash
# Linux / macOS
./mvnw clean javafx:run

# Windows
mvnw.cmd clean javafx:run
```

**3. Ejecutar desde un IDE (IntelliJ IDEA)**

1. Abrir el proyecto (`File > Open` y seleccionar `pom.xml`).
2. Esperar a que Maven descargue las dependencias.
3. Ejecutar `Launcher.java` o `HelloApplication.java`.

## ⚙️ Cómo funciona

La lógica se basa en tres variables de estado dentro de `HelloApplication`:

| Variable | Función |
|---|---|
| `numero` | Guarda el primer operando. |
| `operador` | Guarda la operación pendiente (`+`, `-`, `*`, `/`). |
| `limpiarPantalla` | Indica que el siguiente dígito (o punto) debe reemplazar el contenido de la pantalla. Se activa al elegir un operador y también al presionar `=`. |

Flujo de una operación (`7 + 3 =`):

1. Se presiona `7`: la pantalla muestra `7`.
2. Se presiona `+`: se guarda `numero = 7`, `operador = "+"` y se marca `limpiarPantalla = true`.
3. Se presiona `3`: la pantalla se reemplaza por `3`.
4. Se presiona `=`: se calcula `7 + 3`, se muestra `10.0` y se marca `limpiarPantalla = true`.

Reinicio tras `=`:

- Al terminar el cálculo, `limpiarPantalla = true` hace que el siguiente dígito **reemplace** el resultado y empiece un número nuevo (por ejemplo, después de `10.0`, pulsar `5` muestra `5` y no `10.05`).
- Si después del resultado se elige un operador, el resultado se usa como primer operando de la siguiente operación.

Uso de `=` sin operador:

- Si se presiona `=` sin haber elegido un operador, no hay operación pendiente: la pantalla mantiene el valor que muestra y no se realiza ningún cálculo.

Manejo del punto decimal (`.`):

- Si la pantalla muestra `0` o se acaba de elegir un operador, se escribe `0.`.
- Si el número actual ya contiene un punto, la pulsación se ignora (evita `NumberFormatException` al convertir con `Double.parseDouble`).
- En cualquier otro caso, se agrega el punto al final del número.

## 📸 Evidencias de ejecución y pruebas

La verificación del funcionamiento se documenta con **capturas de pantalla** almacenadas en la carpeta [`evidencias/`](evidencias/). Cada captura muestra la calculadora ejecutándose con el caso indicado.

| N.º | Caso de prueba | Entrada | Resultado esperado | Evidencia |
|---|---|---|---|---|
| 1 | Ejecución inicial | — | Ventana con pantalla en `0` y 17 botones | ![Ejecución inicial](evidencias/01-ejecucion-inicial.png) [Ejecución inicial](evidencias/01-ejecucion-inicial.png)|
| 2 | Suma | `7 + 3 =` | `10.0` | ![Suma](evidencias/02-suma.png) [Suma](evidencias/02-suma.png) |
| 3 | Resta | `5 - 8 =` | `-3.0` | ![Resta](evidencias/03-resta.png) [Resta](evidencias/03-resta.png)|
| 4 | Multiplicación | `4 * 2.5 =` | `10.0` | ![Multiplicación](evidencias/04-multiplicacion.png)  [Multiplicación](evidencias/04-multiplicacion.png)|
| 5 | División | `9 / 4 =` | `2.25` | ![División](evidencias/05-division.png)  [División](evidencias/05-division.png)|
| 6 | División por cero | `8 / 0 =` | `0.0` | ![División por cero](evidencias/06-division-por-cero.png) [División por cero](evidencias/06-division-por-cero.png)|
| 7 | Números decimales | `1.5 + 2.25 =` | `3.75` | ![Decimales](evidencias/07-decimales.png)  [Decimales](evidencias/07-decimales.png) |
| 8 | Doble punto | `3 . . 1 4` | `3.14` (el segundo punto se ignora) | ![Doble punto](evidencias/08-doble-punto.png) [Doble punto](evidencias/08-doble-punto.png) |
| 9 | Botón limpiar | `5 + 2 C` | `0` | ![Limpiar](evidencias/09-boton-limpiar.png)   [Limpiar](evidencias/09-boton-limpiar.png)|
| 10 | Reinicio tras `=` | `2 + 3 = 5` y luego `4` | `4` (número nuevo, no `54`) | ![Reinicio tras igual](evidencias/10-nuevo-numero-tras-resultado.png)  [Reinicio tras igual](evidencias/10-nuevo-numero-tras-resultado.png)|
| 11 | `=` sin operador | `5 =` | `5` (sin operación pendiente, el valor se mantiene) | ![Igual sin operador](evidencias/11-igual-sin-operador.png) [Igual sin operador](evidencias/11-igual-sin-operador.png)|


---

> ***Autora:** Melva P. Suarez C.*  
> ***Repositorio:*** [Calculadora Fx](https://github.com/MelvaSuarez29/calculadora-javafx-mvc.git)  
> El proyecto se realizó con fines académicos, implementa una calculadora básica con interfaz gráfica en JavaFX,
> aplicando conceptos de herencia, encapsulamiento, manejo de eventos con lambdas y utilizando componentes gráficos 
> como Stage, Scene, TextField, Button, GridPane y VBox.   
> Con Maven y configurado con módulos Java (module-info.java).