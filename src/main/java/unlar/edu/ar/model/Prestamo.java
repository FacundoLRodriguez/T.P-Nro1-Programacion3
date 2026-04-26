package unlar.edu.ar.model;

import java.time.LocalDate;
import java.util.Objects;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Prestamo {
    private Libro libro;
    private Estudiante estudiante;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Prestamo)) return false;
        Prestamo that = (Prestamo) o;
        return libro.getIsbn().equals(that.libro.getIsbn()) &&
               estudiante.getLegajo().equals(that.estudiante.getLegajo());
    }

    @Override
    public int hashCode() {
        return Objects.hash(libro.getIsbn(), estudiante.getLegajo());
    }
}