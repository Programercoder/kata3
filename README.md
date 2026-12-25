# Kata 3 – Cliente HTTP y procesamiento de JSON

## 1. Objetivo

El objetivo de esta kata es aprender a consumir un servicio web mediante `HttpClient` de Java, recibir información en formato JSON y transformarla en objetos Java utilizando la biblioteca Gson.

En este ejercicio se utiliza la API pública [Random User Generator](https://randomuser.me/), que proporciona información aleatoria de usuarios. El programa obtiene diez usuarios, procesa sus datos, descarga sus fotografías y muestra la información de los usuarios por consola.

## 2. Tecnologías utilizadas

- **Java 25:** lenguaje de programación utilizado.
- **Maven:** gestión de las dependencias del proyecto.
- **HttpClient:** realización de peticiones HTTP GET.
- **Gson 2.14.0:** conversión de respuestas JSON a objetos Java.
- **IntelliJ IDEA:** entorno de desarrollo y ejecución.

## 3. API utilizada

Se utiliza el servicio web Random User Generator.

**URL de consulta:**

```text
https://randomuser.me/api/?results=10
```

La petición realiza una consulta GET y devuelve un JSON con información de diez usuarios.

Entre los datos recibidos se encuentran:

- Género.
- Nombre y apellidos.
- Ubicación.
- Correo electrónico.
- Teléfono.
- Fotografías del usuario.

## 4. Estructura del proyecto

```text
kata3/
│
├── src/
│   └── main/
│       └── java/
│           └── software/
│               └── ulpgc/
│                   └── katas/
│                       ├── Main.java
│                       ├── DtoUser.java
│                       └── User.java
│
├── Images/
├── pom.xml
├── .gitignore
└── README.md
```

### Clases principales

**Main.java**

Es la clase principal del programa. Se encarga de:

1. Configurar la URL de la API.
2. Crear el cliente HTTP mediante `HttpClient`.
3. Realizar la petición GET.
4. Recibir la respuesta JSON.
5. Procesar los usuarios utilizando Gson.
6. Descargar las fotografías de los usuarios.
7. Crear objetos `User` y mostrar sus datos por consola.

**DtoUser.java**

Representa la estructura de los datos recibidos desde la API. Contiene los campos necesarios para deserializar la respuesta JSON, incluyendo clases internas para representar el nombre, la ubicación, la calle y las fotografías.

**User.java**

Es un `record` que representa los usuarios procesados. Contiene el nombre completo, el género y los datos de la fotografía en formato `byte[]`.

También incluye un `enum Gender` para representar el género de los usuarios.

## 5. Funcionamiento

El programa sigue el siguiente proceso:

1. Se crea una instancia de `HttpClient`.
2. Se configura una petición GET a Random User Generator.
3. Se recibe el cuerpo de la respuesta en formato String.
4. Mediante Gson se obtiene el array `results` del JSON.
5. Cada elemento se deserializa en un objeto `DtoUser`.
6. Se realiza una petición HTTP para descargar la fotografía de cada usuario.
7. Las fotografías se guardan en la carpeta `Images` en formato JPG.
8. Se crea un objeto `User` con el nombre completo, el género y los datos de la fotografía.
9. Finalmente, se muestran los usuarios por consola.

## 6. Instalación y ejecución

### Requisitos previos

- Tener instalado JDK 25.
- Tener IntelliJ IDEA.
- Disponer de conexión a Internet.

### Importar el proyecto

1. Descargar o clonar el repositorio desde GitHub.
2. Abrir IntelliJ IDEA.
3. Seleccionar **File → Open**.
4. Seleccionar la carpeta raíz del proyecto `kata3`.
5. Esperar a que IntelliJ IDEA cargue el proyecto y sus dependencias.
6. Comprobar que el proyecto utiliza JDK 25.

### Ejecutar el programa

1. Abrir la clase `Main.java`.
2. Localizar el método `main`.
3. Hacer clic en el icono verde situado junto al método `main`.
4. Seleccionar **Run 'Main.main()'**.

El programa realizará la petición a Random User Generator, procesará los usuarios recibidos y descargará sus fotografías en la carpeta `Images`.

Los resultados de la ejecución se podrán consultar en la consola de IntelliJ IDEA.

Es necesario disponer de la carpeta `Images` en el directorio de trabajo para guardar las fotografías descargadas.

## 7. Dependencias

La dependencia utilizada en el proyecto es Gson, configurada en el archivo `pom.xml`.

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.14.0</version>
    <scope>compile</scope>
</dependency>
```

La versión de Java configurada para la compilación es Java 25.

## 8. Repetición deliberada de la kata

Para realizar esta práctica se han utilizado tres ramas de Git:

- `master`
- `first-attempt`
- `second-attempt`

Las tres ramas siguen la misma progresión de desarrollo y contienen los mismos commits. Cada repetición mantiene el mismo objetivo, desarrollando progresivamente la consulta HTTP, la deserialización de los datos y la descarga de fotografías.

### 8.1. Primer commit: Consulta HTTP a la API

**Commit:** `feat: add client request to fetch random users from API`

En este primer paso se implementa la comunicación con el servicio web Random User Generator.

Se utiliza `HttpClient` para crear un cliente HTTP y `HttpRequest` para construir una petición GET a la URL de la API, solicitando diez usuarios aleatorios.

La respuesta se recibe mediante `HttpResponse.BodyHandlers.ofString()`, obteniendo el contenido JSON como una cadena de texto.

Finalmente, se muestra la respuesta por consola para comprobar los datos recibidos.

**Objetivo:** establecer la conexión con la API y obtener correctamente su respuesta JSON.

### 8.2. Segundo commit: Deserialización de JSON a objetos Java

**Commit:** `feat: deserialize JSON response into User objects`

En este segundo paso se incorpora la dependencia Gson al proyecto mediante Maven.

Se utiliza Gson para procesar la respuesta JSON y acceder al array `results`, que contiene los usuarios devueltos por la API.

Para representar los datos se utiliza la clase `DtoUser`, que permite deserializar cada elemento del JSON a un objeto Java.

Posteriormente, se extraen el nombre y el apellido de cada usuario, así como su género. Con esta información se crean objetos `User`, que se almacenan en una lista `ArrayList`.

Finalmente, se recorre la lista y se muestran los usuarios procesados por consola.

**Objetivo:** transformar la respuesta JSON recibida de la API en objetos Java y trabajar con los datos mediante clases propias.

### 8.3. Tercer commit: Descarga y almacenamiento de fotografías

**Commit:** `Added user profile pictures and picture parameter to User constructor`

En el último paso se amplía la funcionalidad del programa incorporando la descarga de las fotografías de los usuarios.

Se utiliza la URL de la fotografía grande (`picture.large`) proporcionada por la API para construir una nueva petición GET mediante `HttpRequest`.

La respuesta se recibe como un flujo de entrada (`InputStream`) y se convierte en un array de bytes mediante `readAllBytes()`.

Posteriormente, se utiliza `File` para acceder a la carpeta `Images` y crear un archivo JPG con el nombre y apellido del usuario. Mediante `FileOutputStream` se escriben los bytes de la fotografía en el archivo correspondiente.

También se modifica el constructor de la clase `User` para añadir un tercer parámetro de tipo `byte[]`, que permite almacenar los datos de la fotografía junto al nombre y el género.

**Objetivo:** ampliar los datos procesados de cada usuario incorporando su fotografía, descargándola y almacenándola localmente.

### 8.4. Resumen de la progresión

La evolución del proyecto se divide en tres etapas:

1. **Consulta HTTP:** conexión con la API y recepción de la respuesta JSON.
2. **Deserialización:** conversión de los datos JSON en objetos Java y almacenamiento de los usuarios en una lista.
3. **Descarga de fotografías:** obtención de las imágenes de cada usuario, almacenamiento en la carpeta `Images` e incorporación de los datos de imagen a los objetos `User`.

Esta progresión se ha repetido en las tres ramas del repositorio (`master`, `first-attempt` y `second-attempt`), manteniendo el mismo desarrollo en cada repetición.

## 9. Verificación

El funcionamiento del programa se puede observar mediante la ejecución de la clase `Main`.

La aplicación muestra por consola los usuarios obtenidos de la API y descarga sus fotografías en la carpeta `Images`.



## 10. Vídeo explicativo

En el siguiente enlace se encuentra el vídeo explicativo de la práctica:

[Ver vídeo explicativo de la Kata 3](https://youtu.be/L1WPvm_BPts)

---
