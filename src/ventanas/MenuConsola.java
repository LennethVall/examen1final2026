package ventanas;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.sql.SQLException;
import java.time.LocalDate;

import clases.CombateGimnasio;
import clases.CombateIndividual;
import clases.GestorCombates;
import clases.GestorLiga;
import clases.LigaCombateException;
import clases.LigaCombates;
import clases.TipoLiga;
import utilidades.SuperUtil;

public class MenuConsola {

	public void fillData(File fichL) {
		
		 try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichL))) {

		        LigaCombates liga1 = new LigaCombates("Liga Kanto", TipoLiga.AMATEUR);

		        liga1.getCombates().add(new CombateIndividual(1,"Combate1", LocalDate.now(), 30, "Ash", "Gary"));
		        liga1.getCombates().add(new CombateGimnasio(2,"Combate2", LocalDate.now(), 40, "Brock", 3));
		        liga1.getCombates().add(new CombateIndividual(3,"Combate3", LocalDate.now(), 25, "Misty", "Tracey"));

		        LigaCombates liga2 = new LigaCombates("Liga Johto", TipoLiga.PROFESIONAL);

		        liga2.getCombates().add(new CombateGimnasio(1,"Combate4", LocalDate.now(), 50, "Whitney", 4));
		        liga2.getCombates().add(new CombateIndividual(2,"Combate5", LocalDate.now(), 35, "Gold", "Silver"));
		        liga2.getCombates().add(new CombateGimnasio(3,"Combate6", LocalDate.now(), 45, "Morty", 5));

		        oos.writeObject(liga1);
		        oos.writeObject(liga2);

		        System.out.println("Fichero creado correctamente");

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
	}
	    public static void mostrarMenu() throws LigaCombateException, SQLException {

	        int opcion;

	        do {
	            System.out.println("===== MENÚ PRINCIPAL =====");
	            System.out.println("0. Salir");
	            System.out.println("1. Insertar un nuevo combate");
	            System.out.println("2. Visualizar todos los combates");
	            System.out.println("3. Eliminar un combate de una liga");
	            System.out.println("4. Mostrar combates de la liga");

	            opcion = SuperUtil.leerInt("Elige una opción:", 0, 4);

	            switch (opcion) {
	                case 1:
	                    GestorCombates.insertarCombate();
	                    break;

	                case 2:
	                    GestorCombates.visualizarCombates();
	                    break;

	                case 3:
					GestorLiga.eliminarCombateLiga();
	                    break;

	                case 4:
					GestorLiga.mostrarCombatesLiga();
	                    break;
	                    
	            }

	        } while (opcion != 0);
	    	
	    }}
