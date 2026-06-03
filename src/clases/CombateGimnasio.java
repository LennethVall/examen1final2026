package clases;

import java.time.LocalDate;

public class CombateGimnasio extends Combate {

    private String nombreLider;
    private int numeroPokemon;

    public CombateGimnasio(int id, String nombre, LocalDate fecha, int duracionBase,
                           String nombreLider, int numeroPokemon) {
        super(id,nombre, fecha, duracionBase);
        this.nombreLider = nombreLider;
        this.numeroPokemon = numeroPokemon;
    }

    
    @Override
    public void mostrar() {
        System.out.println("=== Combate de Gimnasio ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Fecha: " + fecha);
        System.out.println("Duración base: " + duracionBase);
        System.out.println("Líder: " + nombreLider);
        System.out.println("Pokémon usados: " + numeroPokemon);
    }

    public String getNombreLider() {
        return nombreLider;
    }

    public int getNumeroPokemon() {
        return numeroPokemon;
    }
}
