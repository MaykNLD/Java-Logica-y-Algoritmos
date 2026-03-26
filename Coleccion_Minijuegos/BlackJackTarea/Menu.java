package BlackJackTarea;

import java.util.Scanner;

public class Menu {

	public static void menuJugadores () {
		
		Scanner teclado = new Scanner (System.in);
		
		String jugadores = null;
		
		do {
			System.out.println("¿Cuantos jugadores van a ser?");
			System.out.println("[1] 1 jugador");
			System.out.println("[2] 2 jugadores");
			System.out.println("[3] 3 jugadores");
			System.out.println("[4] 4 jugadores");
			System.out.println("[5] Salir");
			System.out.print("Escoge: ");
			jugadores = teclado.next();
			
			switch (jugadores) {
			
			case "1":
				BlackJackTarea.J1.BlackJackJ1();
				break;
			case "2":
				BlackJackTarea.J2.BlackJackJ2();
				break;
			case "3":
				BlackJackTarea.J3.BlackJackJ3();
				break;
			case "4":
				BlackJackTarea.J4.BlackJackJ4();
				break;
			case "5":
				break;
			default:
				System.err.println("ERROR: Escoge numero del menu.");
				break;
			}
		} while (!jugadores.equals("5"));
		System.out.println("SALIO DEL JUEGO.");

	}
}
