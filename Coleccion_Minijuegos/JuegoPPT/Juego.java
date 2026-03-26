 package JuegoPPT;

import java.util.Random;
import java.util.Scanner;

public class Juego {

	public static void juegoPiedraPapelTijera() {
		
		Random numerosAleatorios = new Random();
		Scanner teclado = new Scanner (System.in);
		
		//VALOR STATICO 
		final int PIEDRA = 1;
		final int PAPEL  = 2;
		final int TIJERA = 3;
		
		//ENTRADA piedra, papel o tijera
		String jugador = null;
			
		do {	
			
		System.out.println("Elige: piedra, papel, tijera o salir");
		System.out.print("Maquina ya elegio... \nEscoge: ");
		jugador = teclado.next();				
			
			//MAQUINA ELIGE ALEATORIAMENTE 
			int maquinaJugada = numerosAleatorios.nextInt(3)+1;
			
			switch (jugador) {
			
			//PIEDRA
			case "piedra": if (maquinaJugada == PIEDRA) {
				System.out.println("Empate.\n");

				} else if (maquinaJugada == TIJERA){
					System.out.println("Gana jugador.\n");

				} else if (maquinaJugada == PAPEL){
					System.out.println("Gana maquina.\n");
				}
				break;	

			//PAPEL	
			case "papel": if (maquinaJugada == PAPEL) {
				System.out.println("Empate.\n");

				} else if (maquinaJugada == PIEDRA){
					System.out.println("Gana jugador.\n");

				} else if (maquinaJugada == TIJERA){
					System.out.println("Gana maquina.\n");
				}
				break;	

			//TIJERA 
			case "tijera": 
				if (maquinaJugada == TIJERA) {
					System.out.println("Empate\n");
					} else if (maquinaJugada == PAPEL){
					System.out.println("Gana jugador.\n");
					
					} else if (maquinaJugada == PIEDRA){
						System.out.println("Gana maquina.\n");
					}
			    break;
			
			//SALIR    
			case "salir":
				break;
			    
			//ERROR
			default: 
				System.err.println("ERROR: Te has equivocado, vuelve a intentarlo.\n");
				}
			
		} while (!jugador.equals("salir"));	
		System.out.println("TERMINO EL JUEGO.");
	}

}
