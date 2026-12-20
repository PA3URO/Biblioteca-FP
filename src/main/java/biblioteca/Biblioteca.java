package biblioteca;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Lógica de negocio del catálogo y los préstamos. */
public class Biblioteca {
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private int siguienteId = 1;

    public Libro agregar(String titulo, String autor) {
        Libro libro = new Libro(siguienteId, validar(titulo), validar(autor), null);
        libros.put(siguienteId++, libro);
        return libro;
    }

    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }

    public boolean prestar(int id, String persona) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), validar(persona)));
        return true;
    }

    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), null));
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        return true;
    }

    public boolean editarLibro(int id, String titulo, String autor) {
    Libro libro = libros.get(id);

    if (libro == null) {
        return false;
    }

    libros.put(id, new Libro(id, validar(titulo),
            validar(autor), libro.prestatario()));

    return true;
}    // Estadísticas de la biblioteca - v1.2

    public int totalLibros() {
        return libros.size();
    }

    public int librosDisponibles() {
        int disponibles = 0;

        for (Libro libro : libros.values()) {
            if (libro.disponible()) {
                disponibles++;
            }
        }

        return disponibles;
    }

    public int librosPrestados() {
        return totalLibros() - librosDisponibles();
    }

    public double porcentajePrestados() {
        if (totalLibros() == 0) {
            return 0.0;
        }

        return librosPrestados() * 100.0 / totalLibros();
    }
    // Consulta por prestatario - v1.3

public List<Libro> consultarPorPrestatario(String nombre) {
    nombre = validar(nombre);

    List<Libro> resultados = new ArrayList<>();

    for (Libro libro : libros.values()) {
        if (!libro.disponible()) {
            if (libro.prestatario().equalsIgnoreCase(nombre)) {
                resultados.add(libro);
            }
        }
    }

    return resultados;
}
    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}
