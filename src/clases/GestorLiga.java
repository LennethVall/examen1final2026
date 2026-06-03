package clases;

import java.io.*;
import java.util.Scanner;

public class GestorLiga {

    private static final String FICHERO = "liga.dat";
    private static Scanner sc = new Scanner(System.in);

    // ============================
    //  MOSTRAR COMBATES DE UNA LIGA (OPCIÓN 5)
    // ============================
    public static void mostrarCombatesLiga() throws LigaCombateException {

        System.out.print("Nombre de la liga: ");
        String nombreLiga = sc.nextLine();

        boolean encontrada = false;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FICHERO))) {

            while (true) {
                LigaCombates liga = (LigaCombates) ois.readObject();

                if (liga.getNombreLiga().equalsIgnoreCase(nombreLiga)) {
                    encontrada = true;

                    System.out.println("Combates de la liga " + nombreLiga + ":");
                    for (Combate c : liga.getCombates()) {
                        c.mostrar();
                        System.out.println("------------------");
                    }
                }
            }

        } catch (EOFException e) {
            // Fin del fichero
        } catch (Exception e) {
            System.out.println("Error leyendo liga.dat");
        }

        if (!encontrada) {
            throw new LigaCombateException("La liga o el combate no existen");
        }
    }

    // ============================
    //  ELIMINAR COMBATE DE UNA LIGA (OPCIÓN 4)
    // ============================
    public static void eliminarCombateLiga() throws LigaCombateException  {

        System.out.print("Nombre de la liga: ");
        String nombreLiga = sc.nextLine();

        File temp = new File("liga_temp.dat");
        boolean ligaEncontrada = false;
        boolean combateEliminado = false;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FICHERO));
             ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(temp))) {

            while (true) {
                LigaCombates liga = (LigaCombates) ois.readObject();

                if (liga.getNombreLiga().equalsIgnoreCase(nombreLiga)) {
                    ligaEncontrada = true;

                    System.out.println("Combates disponibles:");
                    for (Combate c : liga.getCombates()) {
                        System.out.println("- " + c.getNombre());
                    }

                    System.out.print("Nombre del combate a eliminar: ");
                    String nombreCombate = sc.nextLine();

                    combateEliminado = liga.eliminarCombate(nombreCombate);

                    if (!combateEliminado) {
                        throw new LigaCombateException("La liga o el combate no existen");
                    }
                }

                oos.writeObject(liga);
            }

        } catch (EOFException e) {
            // Fin del fichero
        } catch (Exception e) {
            System.out.println("Error procesando liga.dat");
        }

        if (!ligaEncontrada) {
            throw new LigaCombateException("La liga o el combate no existen");
        }

        // Reemplazar fichero original
        new File(FICHERO).delete();
        temp.renameTo(new File(FICHERO));

        System.out.println("Combate eliminado correctamente.");
    }
}
