package unlar.edu.ar.ui;

import unlar.edu.ar.model.*;
import unlar.edu.ar.service.BibliotecaService;

public class App {
    public static void main(String[] args) {

        BibliotecaService service = new BibliotecaService();

        Libro l1 = new Libro("1", "Java Básico", "Autor A", 2020, true);
        Libro l2 = new Libro("2", "POO Avanzado", "Autor B", 2021, true);
        Libro l3 = new Libro("3", "Estructuras de Datos", "Autor C", 2019, true);
        Libro l4 = new Libro("4", "Algoritmos", "Autor D", 2018, true);
        Libro l5 = new Libro("5", "Bases de Datos", "Autor E", 2022, true);

        service.agregarLibro(l1);
        service.agregarLibro(l2);
        service.agregarLibro(l3);
        service.agregarLibro(l4);
        service.agregarLibro(l5);

        Estudiante e1 = new Estudiante("100", "Juan", "Sistemas", "juan@mail.com");
        Estudiante e2 = new Estudiante("200", "Ana", "Informática", "ana@mail.com");
        Estudiante e3 = new Estudiante("300", "Luis", "Software", "luis@mail.com");

        service.registrarEstudiante(e1);
        service.registrarEstudiante(e2);
        service.registrarEstudiante(e3);

        try {
            service.registrarPrestamo("100", "1");
            service.registrarPrestamo("100", "2");
            service.registrarPrestamo("100", "3");

            service.registrarPrestamo("100", "4");

        } catch (Exception ex) {
            System.out.println("ERROR: " + ex.getMessage());
        }

        try {
            service.registrarPrestamo("999", "1");
        } catch (Exception ex) {
            System.out.println("ERROR: " + ex.getMessage());
        }

        try {
            service.registrarPrestamo("200", "1"); // ya está prestado
        } catch (Exception ex) {
            System.out.println("ERROR: " + ex.getMessage());
        }

        service.registrarDevolucion("1");

        double multa = service.calcularMultaRecursiva(15, 10000);
        System.out.println("Multa por 15 días: $" + multa);

    }
}