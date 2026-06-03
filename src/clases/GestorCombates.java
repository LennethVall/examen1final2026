package clases;

import java.io.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class GestorCombates {

    private static final String FICHERO = "combates.dat";
    private static Scanner sc = new Scanner(System.in);

    // ============================================================
    //  MÉTODO PARA OBTENER EL SIGUIENTE ID (solo 1 constructor con ID)
    // ============================================================
    private static int obtenerSiguienteId() {
        int maxId = 0;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FICHERO))) {
            while (true) {
                Combate c = (Combate) ois.readObject();
                if (c.getId() > maxId) {
                    maxId = c.getId();
                }
            }
        } catch (EOFException e) {
            // fin del fichero
        } catch (Exception e) {
            // fichero no existe o error
        }

        return maxId + 1;
    }

    // ============================================================
    //  OPCIÓN 2: INSERTAR COMBATE
    // ============================================================
    public static void insertarCombate() {

        System.out.print("Nombre del combate: ");
        String nombre = sc.nextLine();

        if (existeCombate(nombre)) {
            System.out.println("El combate ya existe.");
            return;
        }

        System.out.println("1. Combate Gimnasio");
        System.out.println("2. Combate Individual");
        System.out.print("Tipo: ");
        int tipo = Integer.parseInt(sc.nextLine());

        System.out.print("Duración base: ");
        int duracion = Integer.parseInt(sc.nextLine());

        System.out.print("Fecha (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine());

        // Generar ID manualmente
        int id = obtenerSiguienteId();

        Combate nuevo = null;

        if (tipo == 1) {
            System.out.print("Nombre del líder: ");
            String lider = sc.nextLine();

            System.out.print("Número de Pokémon: ");
            int numPoke = Integer.parseInt(sc.nextLine());

            nuevo = new CombateGimnasio(id, nombre, fecha, duracion, lider, numPoke);

        } else {
            System.out.print("Entrenador 1: ");
            String e1 = sc.nextLine();

            System.out.print("Entrenador 2: ");
            String e2 = sc.nextLine();

            nuevo = new CombateIndividual(id, nombre, fecha, duracion, e1, e2);
        }

        guardarCombate(nuevo);
        System.out.println("Combate insertado correctamente.");
    }

    // ============================================================
    //  COMPROBAR SI EXISTE
    // ============================================================
    private static boolean existeCombate(String nombre) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FICHERO))) {

            while (true) {
                Combate c = (Combate) ois.readObject();
                if (c.getNombre().equalsIgnoreCase(nombre)) return true;
            }

        } catch (EOFException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    // ============================================================
    //  GUARDAR COMBATE
    // ============================================================
    private static void guardarCombate(Combate c) {
        try {
            File f = new File(FICHERO);
            FileOutputStream fos = new FileOutputStream(f, true);

            ObjectOutputStream oos = f.exists() && f.length() > 0
                    ? new ObjectOutputStream(fos) {
                        @Override
                        protected void writeStreamHeader() {}
                    }
                    : new ObjectOutputStream(fos);

            oos.writeObject(c);
            oos.close();

        } catch (Exception e) {
            System.out.println("Error guardando combate.");
        }
    }


    // ============================================================
    //  OPCIÓN 3: VISUALIZAR COMBATES
    // ============================================================
    public static void visualizarCombates() {

        Map<Integer, Combate> mapa = new HashMap<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FICHERO))) {

            while (true) {
                Combate c = (Combate) ois.readObject();
                mapa.put(c.getId(), c);
            }

        } catch (EOFException e) {
            // Fin del fichero
        } catch (Exception e) {
            System.out.println("No se pudo leer combates.dat");
        }

        if (mapa.isEmpty()) {
            System.out.println("No hay combates registrados.");
            return;
        }

        System.out.println("LISTA DE COMBATES:");
        for (Combate c : mapa.values()) {
            c.mostrar();
            System.out.println("----------------------");
        }
    }
}
