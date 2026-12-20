
package biblioteca;

import java.util.Scanner;
import java.util.List;

/** Interfaz de consola. */
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregar("Don Quijote de la Mancha", "Miguel de Cervantes");
        biblioteca.agregar("La metamorfosis", "Franz Kafka");

        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Biblioteca-FP v1.3 ===");
                System.out.println("1. Listar libros\n2. Añadir libro\n3. Prestar libro\n4. Devolver libro\n5. Eliminar libro\n6. Editar libro\n7. Estadísticas de la biblioteca\n8. Consultar por prestatario\n0. Salir");

                System.out.print("Opción: ");

                if (!entrada.hasNextLine()) return;

                String opcion = entrada.nextLine().strip();

                try {
                    switch (opcion) {
                        case "1" -> {
                            if (biblioteca.listar().isEmpty()) {
                                System.out.println("Catálogo vacío.");
                            }

                            for (Libro libro : biblioteca.listar()) {
                                String estado = libro.disponible()
                                        ? "Disponible"
                                        : "Prestado a " + libro.prestatario();

                                System.out.printf("%d | %s | %s | %s%n",
                                        libro.id(), libro.titulo(),
                                        libro.autor(), estado);
                            }
                        }

                        case "2" -> {
                            String titulo = leer(entrada, "Título: ");
                            String autor = leer(entrada, "Autor: ");
                            Libro libro = biblioteca.agregar(titulo, autor);

                            System.out.println("Libro añadido. ID: " + libro.id());
                        }

                        case "3" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            String persona = leer(entrada, "Nombre del prestatario: ");

                            System.out.println(biblioteca.prestar(id, persona)
                                    ? "Préstamo registrado."
                                    : "Libro inexistente o no disponible.");
                        }

                        case "4" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));

                            System.out.println(biblioteca.devolver(id)
                                    ? "Devolución registrada."
                                    : "Libro inexistente o no prestado.");
                        }

                        case "5" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));

                            System.out.println(biblioteca.eliminar(id)
                                    ? "Libro eliminado."
                                    : "Libro inexistente o prestado.");
                        }

                        case "6" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            String titulo = leer(entrada, "Nuevo título: ");
                            String autor = leer(entrada, "Nuevo autor: ");

                            if (biblioteca.editarLibro(id, titulo, autor)) {
                                System.out.println("Libro actualizado correctamente.");
                            } else {
                                System.out.println("El libro no existe.");
                            }
                        }

                        case "7" -> {
                            System.out.println("\n=== Estadísticas de la biblioteca ===");
                            System.out.println("Total de libros: " + biblioteca.totalLibros());
                            System.out.println("Libros disponibles: " + biblioteca.librosDisponibles());
                            System.out.println("Libros prestados: " + biblioteca.librosPrestados());

                            System.out.printf("Porcentaje de libros prestados: %.2f%%%n",
                                    biblioteca.porcentajePrestados());
                        }

                        // Consulta por prestatario - v1.3

                        case "8" -> {
                            String nombre = leer(entrada, "Nombre del prestatario: ");

                            List<Libro> resultados =
                                    biblioteca.consultarPorPrestatario(nombre);

                            if (resultados.isEmpty()) {
                                System.out.println("El prestatario no tiene libros en préstamo.");
                            } else {
                                System.out.println("\n=== Libros prestados a " + nombre.strip() + " ===");

                                for (Libro libro : resultados) {
                                    System.out.printf("%d | %s | %s%n",
                                            libro.id(), libro.titulo(), libro.autor());
                                }

                                System.out.println("Total de libros prestados: " + resultados.size());
                            }
                        }

                        case "0" -> {
                            System.out.println("Hasta pronto.");
                            return;
                        }

                        default -> System.out.println("Opción no válida.");
                    }

                } catch (IllegalArgumentException ex) {
                    System.out.println("Entrada no válida: " + ex.getMessage());
                } catch (java.util.NoSuchElementException ex) {
                    return;
                }
            }
        }
    }

    private static String leer(Scanner entrada, String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine();
    }
}
