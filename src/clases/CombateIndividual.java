package clases;

import java.time.LocalDate;

public class CombateIndividual extends Combate {

    private String nombreEntrenador1;
    private String nombreEntrenador2;

    public CombateIndividual(int id, String nombre, LocalDate fecha, int duracionBase,
                             String entrenador1, String entrenador2) {
        super(id, nombre, fecha, duracionBase);
        this.nombreEntrenador1 = entrenador1;
        this.nombreEntrenador2 = entrenador2;
    }

    @Override
    public void mostrar() {
        System.out.println("=== Combate Individual ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Fecha: " + fecha);
        System.out.println("Duración base: " + duracionBase);
        System.out.println("Entrenador 1: " + nombreEntrenador1);
        System.out.println("Entrenador 2: " + nombreEntrenador2);
    }

    public String getNombreEntrenador1() {
        return nombreEntrenador1;
    }

    public String getNombreEntrenador2() {
        return nombreEntrenador2;
    }
}
