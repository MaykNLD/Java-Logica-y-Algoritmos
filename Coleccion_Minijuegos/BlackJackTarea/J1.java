package BlackJackTarea;

import java.util.Random;
import java.util.Scanner;

public class J1 {

	public static boolean BlackJackJ1() {
		
		Scanner teclado = new Scanner(System.in);
		Random numeroAleatorio = new Random();
		
		//JUGADOR UNO
		int cicloJ1 = 0;
		int cartasJ1 = 0;
		int puntosJ1 = 0;

		//CRUPIE
		String crupie = null;
		//VOLVER A JUGAR	
		String volverAlJuego = null;
		//REINICIAR ESTADISTICAS
		boolean reiniciar = false;

		do {	
			//TURNO JUGADOR UNO
			System.out.println("¿Jugador 1 quieres cartas? Solo escribe dame o no.");
				crupie = teclado.next();
				
				//JUGADOR EMPIEZA					
				while(crupie.equals("dame")) {
					for(cicloJ1 = 0; cicloJ1 < 1; cicloJ1++){ //CARTAS ALEATORIAS
							
						cartasJ1 = numeroAleatorio.nextInt(11)+1; 
							
							if (cartasJ1 == 11) { //CARTA J
								cartasJ1 = cartasJ1 - 1;
							}
							else if (cartasJ1 == 12) { //CARTA Q
								cartasJ1 = cartasJ1 - 2;
							}
							else if (cartasJ1 == 13) { //CARTA K
								cartasJ1 = cartasJ1 - 3;
							}
						
						puntosJ1 = puntosJ1 + cartasJ1;	//SUMA DE PUNTOS
										
						System.out.println("Cartas J1: "+puntosJ1);
						}
							
					if (puntosJ1 > 21) {
						System.out.println("Pasaste el limite. Pierdes J1.\nCartas jugador: "+puntosJ1+"\n");
				
						break;
					} else if (puntosJ1 == 21) {
						System.out.println("JUEGO PERFECTO.\n");
						
						break;
					} else {
			           System.out.println("¿Quieres mas cartas jugador uno?");
			           crupie=teclado.next();
							}
					}
				
					//JUGADOR SE VA	
					if (crupie.equals("no")) {			
						System.out.println("\nJugador se retira. Resultado: " + puntosJ1 +" cartas.\n"+"No hay ganador.");			
					} 
					//ENTRADA INCORRECTA
					else if (!crupie.equals("no") && !crupie.equals("dame")) {
						System.err.println("ERROR:  No me estas diciendo lo correcto. Termina Ronda. Pierdes");	
					}
				
					//PEDIR VOLVER A JUGAR
					System.out.println("\n¿Quieren volver a jugar? si o no");
					volverAlJuego = teclado.next();
					
					//REINICIA LA SUMA DE PUNTOS AL VOLVER AL JUEGO
					if (volverAlJuego.equals("si")) {		
						new J1();
						reiniciar = J1.BlackJackJ1();
					} else if (volverAlJuego.equals("no")) {
						break;
					} else {
						System.err.println("ERROR: No me estas diciendo lo correcto. Termina Ronda.");
					}
					
			} while (volverAlJuego.equals("si"));
		      System.out.println("FIN DEL JUEGO\n");

				return reiniciar;
	}
}
