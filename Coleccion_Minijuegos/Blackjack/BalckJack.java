package Blackjack;

import java.util.Random;
import java.util.Scanner;

public class BalckJack {

	/*1ºConseguir que funcione como el blackjack pedir carta hasta que te pases de 21 o hasta que digas no
	2º punto para 4 jugadores(opcional)
	3º Como hacer que el 11 tenga 3 posibilidades de salir(opcional)*/
	
	public static void blackJack() {

		//Random numerosAleatoriosCrupie = new Random();
		Random numerosAleatorios = new Random();
		Scanner teclado = new Scanner (System.in);
		
		//NUMERO DE CARTAS
		int cartasJugador = 0;
		
		//JUGADOR CONTADOR
		int numeroJugador = 0;
		int cicloJugador;
		
		//JUGADORES
		String crupie = null;
		
		//PEDIR
		boolean entradaCorrecta = true;
		//
		String volverAlJuego = null;
		do {
			do {
				System.out.println("Escribe \"dame\" para mas cartas o \"no\" para dejar de jugar.");		
				System.out.println("¿Quieres cartas jugador uno?");
				crupie=teclado.next();
				
				
			//JUGADOR UNO JUEGA	
			if (crupie.equals("dame")) {
				
				for(cicloJugador=0; cicloJugador < 1; cicloJugador++){ //(i < ) DETERMINA LOS NUMEROS QUE SALDRAN POR PANTALLA
					
					cartasJugador = numerosAleatorios.nextInt(11)+1; //nextInt(11)+1; DETERMINA QUE SERAN DE 1 A 11 
					numeroJugador = numeroJugador + cartasJugador;	
					
					System.out.println("Cartas jugador uno: "+numeroJugador+"\n");
					
				} 
				
				
				
				if (numeroJugador == 21) {
					System.out.println("JUEGO PERFECTO.\n");
					
				} else if (numeroJugador > 21) {
					System.out.println("Pasaste el limite. Pierdes jugador uno.\nCartas jugador: "+numeroJugador+"\n");
					entradaCorrecta=false;
				}
				
			
			//JUGADOR SE VA	
			} else if (crupie.equals("no")) {
				entradaCorrecta=false;
				System.out.println("\nJugador se retira. Resultado: " + numeroJugador +" cartas.\n"+"No hay ganador.");
				
			} else {
				System.err.println("ERROR: No me estas diciendo lo correcto. Introduzca dame o no.");
			}
			
		} while (entradaCorrecta);
			
			System.out.println("\n¿Quieren volver a jugar? si o no");
			entradaCorrecta=true;
			volverAlJuego = teclado.next();
			
	} while (volverAlJuego.equals("si"));
      System.out.println("\nFIN DEL JUEGO");

	}

}
