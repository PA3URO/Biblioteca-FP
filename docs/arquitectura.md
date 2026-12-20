# Arquitectura de Biblioteca-FP

El programa está dividido en tres clases para separar interfaz, datos y lógica de negocio.

| Clase | Responsabilidad |
|---|---|
| `Main` | Leer opciones y mostrar resultados por consola. |
| `Libro` | Representar el ID, título, autor y prestatario mediante un record. |
| `Biblioteca` | Mantener el catálogo y gestionar las operaciones de alta, préstamo, devolución y baja. |

`Main` llama a los métodos de `Biblioteca`; esta clase utiliza un `LinkedHashMap<Integer, Libro>` para almacenar los libros y conservar el orden de inserción. Un libro está disponible cuando `prestatario` es `null`. Al prestar o devolver, se crea un nuevo record con el estado actualizado. El ID es secuencial y no se reutiliza durante una ejecución.

Los datos residen en RAM. Esta versión no implementa búsquedas, categorías, plazos de devolución ni persistencia en disco. Son posibilidades de mejora, no requisitos obligatorios: cada alumno debe imaginar tres mejoras propias para el Reto 1.2.

## Mejora v1.1 - Edición de libros

Para incorporar la edición de libros se mantendrá la estructura original del programa, formada por las clases Main, Libro y Biblioteca.

### Responsabilidades de las clases

| Clase | Responsabilidad |
|---|---|
| Main | Mostrar la nueva opción del menú y solicitar el ID, el título y el autor. |
| Libro | Representar los datos actualizados del libro. |
| Biblioteca | Buscar el libro por su ID, validar los datos y actualizar el catálogo. |

### Funcionamiento

La clase Main solicitará los nuevos datos al usuario y llamará a un método de la clase Biblioteca.

Biblioteca comprobará que el ID existe y que el título y el autor no están vacíos.

Como Libro es un record, se creará un nuevo objeto con el título y el autor actualizados, conservando el ID y el prestatario original.

El nuevo objeto sustituirá al anterior dentro del LinkedHashMap.

Si los datos introducidos no son válidos, se mostrará un mensaje de error y se conservarán los datos originales.

## Mejora v1.2 - Estadísticas de la biblioteca

Para incorporar las estadísticas se mantendrá la
estructura original del programa.

### Responsabilidades de las clases

| Clase | Responsabilidad |
|---|---|
| Main | Mostrar la nueva opción del menú y los resultados. |
| Biblioteca | Calcular las estadísticas de los libros. |
| Libro | Proporcionar información sobre el estado del libro. |

### Cálculo de las estadísticas

- Total: cantidad de libros registrados.
- Disponibles: libros sin prestatario.
- Prestados: libros con prestatario.
- Porcentaje: (libros prestados / total de libros) * 100.

Si el total de libros es 0, el porcentaje será 0
para evitar una división entre cero.


## Mejora v1.3 - Consulta por prestatario

Para incorporar la consulta por prestatario se mantendrá
la estructura original del programa, formada por las
clases Main, Libro y Biblioteca.

### Responsabilidades de las clases

| Clase | Responsabilidad |
|---|---|
| Main | Mostrar la opción 8 del menú, solicitar el nombre del prestatario y mostrar los resultados. |
| Biblioteca | Buscar los libros prestados a la persona indicada y validar el nombre introducido. |
| Libro | Proporcionar el ID, título, autor y nombre del prestatario. |

### Funcionamiento

La clase Main solicitará el nombre del prestatario
y llamará a un método de la clase Biblioteca.

Biblioteca recorrerá los libros almacenados en el
LinkedHashMap y comprobará cuáles están prestados
a la persona indicada.

Los libros encontrados se almacenarán en una lista
que será devuelta a la clase Main para mostrar
los resultados por consola.

### Validaciones

- El nombre del prestatario no puede estar vacío.
- Se eliminarán los espacios al principio y al final.
- La búsqueda no distinguirá entre mayúsculas y minúsculas.
- Los libros disponibles no se incluirán en los resultados.
- Si no existen coincidencias, se mostrará un mensaje informativo.

Esta consulta no modificará los datos del catálogo
ni el estado de préstamo de los libros.