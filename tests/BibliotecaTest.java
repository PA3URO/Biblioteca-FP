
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

        boolean editado = biblioteca.editarLibro(id, "El principito", "Antoine de Saint-Exupery");

        comprobar(editado
                && biblioteca.listar().get(0).titulo().equals("El principito")
                && biblioteca.listar().get(0).autor().equals("Antoine de Saint-Exupery"),
                "Editar libro existente");

        // T12: Editar un ID inexistente

        comprobar(!biblioteca.editarLibro(999, "Nuevo libro", "Nuevo autor")
                && biblioteca.listar().size() == 1,
                "Rechazar edición de ID inexistente");

        // T13: Editar con título vacío

        boolean tituloInvalido = false;

        try {
            biblioteca.editarLibro(id, "", "Nuevo autor");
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
            biblioteca.editarLibro(id, "Nuevo título", "");
        } catch (IllegalArgumentException ex) {
            autorInvalido = true;
        }

        comprobar(autorInvalido
                && biblioteca.listar().get(0).titulo().equals("El principito")
                && biblioteca.listar().get(0).autor().equals("Antoine de Saint-Exupery"),
                "Rechazar edición con autor vacío");

        // T15: Editar un libro prestado

        biblioteca.prestar(id, "Pablo");

        boolean editadoPrestado = biblioteca.editarLibro(id, "Nuevo título", "Nuevo autor");

        comprobar(editadoPrestado
                && !biblioteca.listar().get(0).disponible()
                && biblioteca.listar().get(0).prestatario().equals("Pablo")
                && biblioteca.listar().get(0).titulo().equals("Nuevo título")
                && biblioteca.listar().get(0).autor().equals("Nuevo autor"),
                "Editar libro conservando el préstamo");

        // T16: Conservar el ID original

        comprobar(biblioteca.listar().get(0).id() == id,
                "Conservar ID original después de editar");
        // Nuevas pruebas v1.2 - Estadísticas de la biblioteca

        Biblioteca estadisticas = new Biblioteca();

        Libro libro1 = estadisticas.agregar("Libro A", "Autor A");
        estadisticas.agregar("Libro B", "Autor B");
        estadisticas.agregar("Libro C", "Autor C");
        estadisticas.agregar("Libro D", "Autor D");

        estadisticas.prestar(libro1.id(), "Pablo");

        // T17: Cantidad total de libros

        comprobar(estadisticas.totalLibros() == 4,
                "Cantidad total de libros");

        // T18: Cantidad de libros disponibles

        comprobar(estadisticas.librosDisponibles() == 3,
                "Cantidad de libros disponibles");

        // T19: Cantidad de libros prestados

        comprobar(estadisticas.librosPrestados() == 1,
                "Cantidad de libros prestados");

        // T20: Porcentaje de libros prestados

        comprobar(estadisticas.porcentajePrestados() == 25.0,
                "Porcentaje de libros prestados");

        // T21: Biblioteca vacía

        Biblioteca vacia = new Biblioteca();

        comprobar(vacia.totalLibros() == 0
                && vacia.librosDisponibles() == 0
                && vacia.librosPrestados() == 0
                && vacia.porcentajePrestados() == 0.0,
                "Estadísticas de biblioteca vacía");

        // T22: Actualizar estadísticas después de un préstamo

        Libro libro2 = estadisticas.listar().get(1);

        estadisticas.prestar(libro2.id(), "Ana");

        comprobar(estadisticas.totalLibros() == 4
                && estadisticas.librosDisponibles() == 2
                && estadisticas.librosPrestados() == 2
                && estadisticas.porcentajePrestados() == 50.0,
                "Estadísticas después de un préstamo");

        // T23: Actualizar estadísticas después de una devolución

        estadisticas.devolver(libro1.id());

        comprobar(estadisticas.totalLibros() == 4
                && estadisticas.librosDisponibles() == 3
                && estadisticas.librosPrestados() == 1
                && estadisticas.porcentajePrestados() == 25.0,
                "Estadísticas después de una devolución");
                        // Nuevas pruebas v1.3 - Consulta por prestatario

        Biblioteca consultas = new Biblioteca();

        Libro prestamo1 = consultas.agregar("Don Quijote", "Miguel de Cervantes");
        Libro prestamo2 = consultas.agregar("La metamorfosis", "Franz Kafka");
        Libro prestamo3 = consultas.agregar("El principito", "Antoine de Saint-Exupery");

        consultas.prestar(prestamo1.id(), "Pablo");
        consultas.prestar(prestamo3.id(), "Ana");

        // T24: Consultar un prestatario con un libro

        comprobar(consultas.consultarPorPrestatario("Pablo").size() == 1
                && consultas.consultarPorPrestatario("Pablo").get(0).id() == prestamo1.id(),
                "Consultar prestatario con un libro");

        // T25: Consultar un prestatario con varios libros

        consultas.prestar(prestamo2.id(), "Pablo");

        comprobar(consultas.consultarPorPrestatario("Pablo").size() == 2
                && consultas.consultarPorPrestatario("Pablo").get(0).id() == prestamo1.id()
                && consultas.consultarPorPrestatario("Pablo").get(1).id() == prestamo2.id(),
                "Consultar prestatario con varios libros");

        // T26: Consultar un prestatario sin préstamos

        comprobar(consultas.consultarPorPrestatario("Luis").isEmpty(),
                "Consultar prestatario sin préstamos");

        // T27: Consultar con mayúsculas y minúsculas

        comprobar(consultas.consultarPorPrestatario("PABLO").size() == 2
                && consultas.consultarPorPrestatario("pablo").size() == 2,
                "Consulta sin distinguir mayúsculas y minúsculas");

        // T28: Consultar con un nombre vacío

        boolean nombreInvalido = false;

        try {
            consultas.consultarPorPrestatario(" ");
        } catch (IllegalArgumentException ex) {
            nombreInvalido = true;
        }

        comprobar(nombreInvalido,
                "Rechazar consulta con nombre vacío");

        // T29: Consultar después de una devolución

        consultas.devolver(prestamo1.id());

        comprobar(consultas.consultarPorPrestatario("Pablo").size() == 1
                && consultas.consultarPorPrestatario("Pablo").get(0).id() == prestamo2.id(),
                "Consulta después de una devolución");
        System.out.println(pruebas + " pruebas superadas.");
    }
}
