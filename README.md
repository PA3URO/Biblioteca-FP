# Biblioteca-FP v1.0 — Reto 1.2

Aplicación de consola en Java para gestionar el catálogo y los préstamos de una biblioteca. Permite añadir, listar, prestar, devolver y eliminar libros disponibles. Incluye dos libros de ejemplo al arrancar. Los datos se mantienen en memoria y se pierden al cerrar. No requiere Maven, Gradle ni base de datos.

## 1. Requisitos e instalación

- JDK 17 o superior (recomendado JDK 21).
- Git y Visual Studio Code (recomendados para el reto).
- En Windows, instalar el JDK desde PowerShell:

```powershell
winget install --id EclipseAdoptium.Temurin.21.JDK -e
```

Alternativa: https://adoptium.net/temurin/releases/ (JDK 21, instalador Windows adecuado a la arquitectura del equipo; habilitar PATH y JAVA_HOME si se ofrecen). Reiniciar la terminal/VS Code tras instalar.

```powershell
java -version
javac -version
```

## 2. Compilación y ejecución

Descomprimir el ZIP o clonar el repositorio. Abrir la carpeta raíz `Biblioteca-FP` en VS Code y ejecutar en la terminal (Windows, Linux o macOS):

```sh
javac -encoding UTF-8 -d out src/main/java/biblioteca/Libro.java src/main/java/biblioteca/Biblioteca.java src/main/java/biblioteca/Main.java
java -cp out biblioteca.Main
```

`javac` traduce los archivos `.java` a bytecode `.class` en `out/`; `-encoding UTF-8` establece la codificación y `-d out` el destino. `java` ejecuta la clase principal a través de la JVM; `-cp out` indica dónde buscar clases y `biblioteca.Main` incluye el nombre del paquete. Recompilar después de modificar Java.

## 3. Uso

| Opción | Acción |
|---|---|
| 1 | Listar libros, ID, título, autor y estado. |
| 2 | Añadir un libro con título y autor. |
| 3 | Prestar un libro disponible indicando ID y prestatario. |
| 4 | Devolver un libro prestado indicando ID. |
| 5 | Eliminar un libro disponible por ID. |
| 0 | Salir. |

## 4. Estructura

- `src/main/java/biblioteca/Main.java`: menú y entrada/salida de consola.
- `src/main/java/biblioteca/Libro.java`: modelo de datos.
- `src/main/java/biblioteca/Biblioteca.java`: catálogo, préstamos y validaciones.
- `docs/`: arquitectura y documentación de las próximas versiones.
- `tests/`: pruebas iniciales e informes futuros.
- `.github/`: plantillas de Issues, PR y guías de ramas, commits, Milestones y Releases.
- `.gitignore`: excluye binarios, archivos locales y datos generados.

## 5. Pruebas

Después de compilar el proyecto, ejecutar:

```sh
javac -encoding UTF-8 -cp out -d out tests/BibliotecaTest.java
java -cp out BibliotecaTest
```

Consultar también [pruebas manuales](tests/README.md) y [arquitectura](docs/arquitectura.md).

## 6. Flujo de trabajo individual del reto

Cada alumno debe crear y gestionar su propio repositorio, completar las tres Milestones y las nueve Issues. El grupo se utiliza exclusivamente para la presentación final; no se reparten las tareas de Git ni se comparte el repositorio.

Publicar la versión inicial en `main`, crear `develop` desde ella y publicar ambas ramas. Crear una rama por Issue. Las ramas DOCS y FEATURE parten de develop; TEST puede partir de FEATURE para probar la mejora. Cuando las tres tareas estén listas, abrir las PR e integrar en orden DOCS, FEATURE y TEST mediante merge commits. Las PR de Issues apuntan a `develop` (usar `Refs #N`). Al integrar las tres tareas de una Milestone en `develop`, abrir una PR de `develop` a `main` con `Closes #N` para cada Issue que se completa. Revisar personalmente los cambios, integrar, actualizar ramas y crear el tag/release correspondiente. No trabajar directamente en `main` ni `develop`. Consultar [.github/CONTRIBUTING.md](.github/CONTRIBUTING.md).

Las plantillas de ramas, commits, Milestones y Releases se consultan manualmente. Crear las etiquetas que falten antes de abrir Issues. No subir `out/` ni datos locales.

## v1.1 - Edición de libros (funcionalidad prevista)

Esta mejora permitirá modificar el título y el autor de un libro existente sin necesidad de eliminarlo y volverlo a registrar.

### Instrucciones de uso

1. Seleccionar la opción 6. Editar libro.
2. Introducir el ID del libro que se desea modificar.
3. Introducir el nuevo título.
4. Introducir el nuevo autor.
5. Listar los libros para comprobar los cambios.

### Validaciones

- El ID del libro debe existir.
- El título y el autor no pueden estar vacíos.
- El libro debe conservar su ID original.
- El estado de préstamo y el prestatario no deben modificarse.

### Ejemplo de uso

- ID: 3
- Nuevo título: Once minutos
- Nuevo autor: Paulo Coelho

El programa actualizará los datos del libro y conservará su identificación y estado de préstamo.

## Mejora v1.2 - Estadísticas de la biblioteca

Esta mejora permite consultar un resumen del estado actual
de la biblioteca desde el menú principal.

### Funcionamiento

- Seleccionar la opción 7 del menú principal.
- Mostrar el total de libros registrados.
- Mostrar la cantidad de libros disponibles.
- Mostrar la cantidad de libros prestados.
- Mostrar el porcentaje de libros en préstamo.

### Cálculo del porcentaje

Porcentaje = (libros prestados / total de libros) * 100.

Si no hay libros registrados, todos los valores serán 0
y el porcentaje será 0 %.

### Ejemplo de uso

```text
--- Estadísticas de la biblioteca ---
Total de libros: 10
Libros disponibles: 7
Libros prestados: 3
Porcentaje de préstamos: 30 %
```


## Mejora v1.3 - Consulta por prestatario

Esta mejora permitirá consultar los libros que tiene
prestados una persona mediante su nombre.

### Instrucciones de uso

1. Seleccionar la opción 8 del menú principal.
2. Introducir el nombre del prestatario.
3. Consultar los libros que tiene actualmente en préstamo.
4. El programa mostrará el ID, título y autor de cada libro.

### Funcionamiento

- Buscar los libros asociados al nombre introducido.
- Mostrar únicamente los libros que están prestados a esa persona.
- Si el prestatario no tiene libros en préstamo, mostrar un mensaje informativo.
- Los libros disponibles no aparecerán en los resultados.

### Validaciones

- El nombre del prestatario no puede estar vacío.
- Se eliminarán los espacios innecesarios al principio y al final del nombre.
- La búsqueda no distinguirá entre mayúsculas y minúsculas.
- La consulta no modificará los datos de los libros ni su estado de préstamo.

### Ejemplo de uso

```text
8. Consultar libros por prestatario

Opción: 8
Nombre del prestatario: Pablo

--- Libros prestados a Pablo ---

1 | Don Quijote de la Mancha | Miguel de Cervantes
2 | La metamorfosis | Franz Kafka
```

Si el prestatario no tiene libros en préstamo:

```text
No se encontraron libros prestados a esta persona.
```

Si se introduce un nombre vacío:

```text
Entrada no válida: El texto no puede estar vacío.
```