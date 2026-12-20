
import biblioteca.Biblioteca;
import biblioteca.Libro;

public class BibliotecaTest {
    private static int pruebas = 0;

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        pruebas++;
        System.out.println("PASS: " + nombre);
    }

    public static void main(String[] args) {

        // Pruebas originales v1.0

        Biblioteca b = new Biblioteca();
        Libro a = b.agregar("Libro A", "Autor A");
        Libro c = b.agregar("Libro B", "Autor B");

        comprobar(a.id() != c.id() && b.listar().size() == 2, "Alta e identificadores únicos");
        comprobar(a.disponible(), "Disponibilidad inicial");
        comprobar(b.prestar(a.id(), "Ana") && !b.listar().get(0).disponible(), "Préstamo");
        comprobar(!b.prestar(a.id(), "Luis"), "Rechazar préstamo duplicado");
        comprobar(!b.eliminar(a.id()), "No eliminar un libro prestado");
        comprobar(b.devolver(a.id()) && b.listar().get(0).disponible(), "Devolución");
        comprobar(!b.devolver(a.id()), "Rechazar devolución duplicada");
        comprobar(b.eliminar(a.id()) && b.listar().size() == 1, "Eliminar libro disponible");
        comprobar(!b.prestar(999, "Ana") && !b.devolver(999) && !b.eliminar(999), "ID inexistente");

        boolean invalido = false;

        try {
            b.agregar(" ", "Autor");
        } catch (IllegalArgumentException ex) {
            invalido = true;
        }

        comprobar(invalido && b.listar().size() == 1, "Validación de título vacío");


        // Nuevas pruebas v1.1 - Edición de libros

        Biblioteca biblioteca = new Biblioteca();

        Libro libro = biblioteca.agregar("Libro original", "Autor original");

        int id = libro.id();

        // T11: Editar un libro existente

        boolean editado = biblioteca.editar(id, "El principito", "Antoine de Saint-Exupery");

        comprobar(editado
                && biblioteca.listar().get(0).titulo().equals("El principito")
                && biblioteca.listar().get(0).autor().equals("Antoine de Saint-Exupery"),
                "Editar libro existente");

        // T12: Editar un ID inexistente

        comprobar(!biblioteca.editar(999, "Nuevo libro", "Nuevo autor")
                && biblioteca.listar().size() == 1,
                "Rechazar edición de ID inexistente");

        // T13: Editar con título vacío

        boolean tituloInvalido = false;

        try {
            biblioteca.editar(id, "", "Nuevo autor");
        } catch (IllegalArgumentException ex) {
            tituloInvalido = true;
        }

        comprobar(tituloInvalido
                && biblioteca.listar().get(0).titulo().equals("El principito")
                && biblioteca.listar().get(0).autor().equals("Antoine de Saint-Exupery"),
                "Rechazar edición con título vacío");

        // T14: Editar con autor vacío

        boolean autorInvalido = false;

        try {
            biblioteca.editar(id, "Nuevo título", "");
        } catch (IllegalArgumentException ex) {
            autorInvalido = true;
        }

        comprobar(autorInvalido
                && biblioteca.listar().get(0).titulo().equals("El principito")
                && biblioteca.listar().get(0).autor().equals("Antoine de Saint-Exupery"),
                "Rechazar edición con autor vacío");

        // T15: Editar un libro prestado

        biblioteca.prestar(id, "Pablo");

        boolean editadoPrestado = biblioteca.editar(id, "Nuevo título", "Nuevo autor");

        comprobar(editadoPrestado
                && !biblioteca.listar().get(0).disponible()
                && biblioteca.listar().get(0).prestatario().equals("Pablo")
                && biblioteca.listar().get(0).titulo().equals("Nuevo título")
                && biblioteca.listar().get(0).autor().equals("Nuevo autor"),
                "Editar libro conservando el préstamo");

        // T16: Conservar el ID original

        comprobar(biblioteca.listar().get(0).id() == id,
                "Conservar ID original después de editar");

        System.out.println(pruebas + " pruebas superadas.");
    }
}

## Pruebas v1.1 - Edición de libros

| ID | Acción | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|---|
| T11 | Editar un libro existente | Se actualizan el título y el autor | Datos actualizados correctamente | PASS |
| T12 | Editar un ID inexistente | Se rechaza la edición | Edición rechazada | PASS |
| T13 | Editar con título vacío | Se rechaza la edición | Edición rechazada | PASS |
| T14 | Editar con autor vacío | Se rechaza la edición | Edición rechazada | PASS |
| T15 | Editar un libro prestado | Se conserva el préstamo | Préstamo conservado | PASS |
| T16 | Comprobar el ID después de editar | Se mantiene el ID original | ID conservado | PASS |

### Resultado de las pruebas automatizadas

- Pruebas anteriores: 10 superadas.
- Nuevas pruebas de edición: 6 superadas.
- Total de pruebas: 16.
- Pruebas fallidas: 0.

Todas las pruebas se han ejecutado correctamente.

## Pruebas v1.2 - Estadísticas de la biblioteca

| ID | Prueba | Resultado esperado | Estado |
|---|---|---|---|
| T17 | Cantidad total de libros | 4 libros | PASS |
| T18 | Cantidad de libros disponibles | 3 libros | PASS |
| T19 | Cantidad de libros prestados | 1 libro | PASS |
| T20 | Porcentaje de libros prestados | 25 % | PASS |
| T21 | Biblioteca vacía | Todos los valores a cero | PASS |
| T22 | Estadísticas después de un préstamo | 2 disponibles, 2 prestados y 50 % | PASS |
| T23 | Estadísticas después de una devolución | 3 disponibles, 1 prestado y 25 % | PASS |

### Resultados de las pruebas v1.2

- Pruebas originales v1.0: 10 superadas.
- Pruebas de edición v1.1: 6 superadas.
- Nuevas pruebas de estadísticas v1.2: 7 superadas.
- Total de pruebas ejecutadas: 23.
- Pruebas superadas: 23.
- Pruebas fallidas: 0.

Las estadísticas funcionan correctamente y las funcionalidades anteriores se mantienen operativas.

## Nuevas pruebas v1.3 - Consulta por prestatario

| ID | Prueba | Resultado esperado | Estado |
|---|---|---|---|
| T24 | Consultar prestatario con un libro | Mostrar el libro prestado | PASS |
| T25 | Consultar prestatario con varios libros | Mostrar todos sus libros prestados | PASS |
| T26 | Consultar prestatario sin préstamos | Devolver una lista vacía | PASS |
| T27 | Consultar con mayúsculas y minúsculas | Obtener los mismos resultados | PASS |
| T28 | Consultar con nombre vacío | Rechazar la consulta | PASS |
| T29 | Consultar después de una devolución | Excluir el libro devuelto | PASS |

### Resultados acumulados

- Pruebas originales v1.0: 10 superadas.
- Pruebas de edición v1.1: 6 superadas.
- Pruebas de estadísticas v1.2: 7 superadas.
- Pruebas de consulta por prestatario v1.3: 6 superadas.
- Total de pruebas ejecutadas: 29.
- Pruebas superadas: 29.
- Pruebas fallidas: 0.
- Porcentaje de éxito: 100 %.