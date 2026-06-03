package clases;

import java.time.LocalDate;

public abstract class Combate {

        protected int id;
    protected String nombre;
    protected LocalDate fecha;
    protected int duracionBase;

    public Combate(int id, String nombre, LocalDate fecha, int duracionBase) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.duracionBase = duracionBase;
        
        
        }
    

    
    public abstract void mostrar();

    
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getDuracionBase() {
        return duracionBase;
    }
}
