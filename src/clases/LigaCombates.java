package clases;

import java.util.ArrayList;

public class LigaCombates {

    private String nombreLiga;
    private TipoLiga tipoLiga;
    private ArrayList<Combate> combates;

    public LigaCombates(String nombreLiga, TipoLiga tipoLiga) {
        this.nombreLiga = nombreLiga;
        this.tipoLiga = tipoLiga;
        this.combates = new ArrayList<>();
    }

 
    public void agregarCombate(Combate c) {
        combates.add(c);
    }

    
    public boolean eliminarCombate(String nombreCombate) {
        for (int i = 0; i < combates.size(); i++) {
            Combate c = combates.get(i);
            if (c.getNombre().equalsIgnoreCase(nombreCombate)) {
                combates.remove(i);
                return true;
            }
        }
        return false;
    }


   
    public void mostrarCombates() {
        if (combates.isEmpty()) {
            System.out.println("No hay combates en la liga.");
            return;
        }

        System.out.println("=== Combates de la liga " + nombreLiga + " ===");
        for (Combate c : combates) {
            c.mostrar(); 
            System.out.println("------------------------");
        }
    }

    public String getNombreLiga() {
        return nombreLiga;
    }

    public TipoLiga getTipoLiga() {
        return tipoLiga;
    }

    public ArrayList<Combate> getCombates() {
        return combates;
    }
}
