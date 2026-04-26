package unlar.edu.ar.service;

import unlar.edu.ar.model.*;
import unlar.edu.ar.exception.*;
import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BibliotecaService {

    private List<Libro> catalogo = new ArrayList<>();
    private Map<String, Estudiante> registroEstudiantes = new HashMap<>();
    private Set<Prestamo> prestamosActivos = new HashSet<>();

    public void agregarLibro(Libro libro) {
        catalogo.add(libro);
    }

    public void registrarEstudiante(Estudiante estudiante) {
        registroEstudiantes.put(estudiante.getLegajo(), estudiante);
    }

    public List<Libro> buscarLibro(String titulo) {
        return catalogo.stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void registrarPrestamo(String legajo, String isbn) 
            throws EstudianteNoEncontradoException, LibroNoDisponibleException, LimitePrestamosExcedidoException {
        
        Estudiante est = registroEstudiantes.get(legajo);
        if (est == null) throw new EstudianteNoEncontradoException("Legajo no encontrado.");

        long cantidad = prestamosActivos.stream()
                .filter(p -> p.getEstudiante().getLegajo().equals(legajo))
                .count();
        if (cantidad >= 3) throw new LimitePrestamosExcedidoException("El estudiante ya tiene 3 libros.");

        Libro libro = catalogo.stream()
                .filter(l -> l.getIsbn().equals(isbn) && l.isDisponible())
                .findFirst()
                .orElseThrow(() -> new LibroNoDisponibleException("Libro no disponible."));

        Prestamo p = new Prestamo(libro, est, LocalDate.now(), LocalDate.now().plusDays(7));
        prestamosActivos.add(p);
        libro.setDisponible(false);
    }
    
    public void registrarDevolucion(String isbn) {
        Prestamo prestamoEncontrado = prestamosActivos.stream()
                .filter(p -> p.getLibro().getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);

        if (prestamoEncontrado != null) {
            LocalDate hoy = LocalDate.now();
            
            if (hoy.isAfter(prestamoEncontrado.getFechaDevolucion())) {
                long dias = ChronoUnit.DAYS.between(prestamoEncontrado.getFechaDevolucion(), hoy);
                
                double multa = calcularMultaRecursiva((int)dias, 10000.0);
                System.out.println("MULTA CALCULADA RECURSIVAMENTE: $" + multa);
            }

            prestamoEncontrado.getLibro().setDisponible(true);
            prestamosActivos.remove(prestamoEncontrado);
            System.out.println("Devolución exitosa.");
        }
    }


    public List<Prestamo> listarPrestamosPorEstudiante(String legajo) {
        return prestamosActivos.stream()
                .filter(p -> p.getEstudiante().getLegajo().equals(legajo))
                .collect(Collectors.toList());
    }

    public double calcularMultaRecursiva(int diasRetraso, double valorLibro) {
    if (diasRetraso <= 0) return 0;

    if (diasRetraso > 30) diasRetraso = 30;

    return (valorLibro * 0.01) + calcularMultaRecursiva(diasRetraso - 1, valorLibro);
}

}