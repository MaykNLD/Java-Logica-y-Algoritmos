package BlackJackTarea;

import java.util.Random;
import java.util.Scanner;

public class J2 {

	public static boolean BlackJackJ2() {
		
		Scanner teclado = new Scanner(System.in);
		Random numeroAleatorio = new Random();
		
		//JUGADOR UNO
		int cicloJ1 = 0;
		int cartasJ1 = 0;
		int puntosJ1 = 0;
		//JUGADOR DOS
		int cicloJ2 = 0;
		int cartasJ2 = 0;
		int puntosJ2 = 0;

		//CRUPIE
		String crupie = null;
		//VOLVER A JUGAR	
		String volverAlJuego = null;
		//REINICIA ESTADISTICAS
		boolean reiniciar = false;
		do {	
			//TURNO JUGADOR UNO
			System.out.println("¿Jugador 1 quieres cartas? Solo escribe dame o no.");
				crupie = teclado.next();
					
			while (crupie.equals("dame")) {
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
						System.out.println("J1 perdido");  
						break;
			            } else if (puntosJ1 == 21) {
			            	System.out.println("J1 JUGADA PERFECTA.");
		            	break;
			            } else {
			            	System.out.println("¿Quieres mas cartas jugador uno?");
			            	crupie=teclado.next();
						}
					
					//SE RETIRA
					} if (crupie.equals("no")) {
						System.out.println("Paso al siguiente jugador.");
					//ENTRADA INCORRECTA
					} else if (!crupie.equals("no") && !crupie.equals("dame")) {
						System.err.println("ERROR: Sigue las reglas. Paso a siguiente jugador.");
					}
							
			//TURNO JUGADOR DOS
			System.out.println("\n¿Jugador 2 quieres cartas? Solo escribe dame o no.");
			crupie = teclado.next();
						
			while (crupie.equals("dame")) {
				for(cicloJ2 = 0; cicloJ2 < 1; cicloJ2++){ //CARTAS ALEATORIAS
								
				cartasJ2 = numeroAleatorio.nextInt(11)+1; 
				
					if (cartasJ2 == 11) { //CARTA J
						cartasJ2 = cartasJ2 - 1;
					}
					else if (cartasJ2 == 12) { //CARTA Q
						cartasJ2 = cartasJ2 - 2;
					}
					else if (cartasJ2 == 13) { //CARTA K
						cartasJ2 = cartasJ2 - 3;
					}
				
				puntosJ2 = puntosJ2 + cartasJ2;	//SUMA DE PUNTOS
										
				System.out.println("Cartas jugador 2: "+puntosJ2);
				}
					if (puntosJ2 > 21) {
						System.out.println("J2 perdido");  
						break;
						
		            } else if (puntosJ2 == 21) {
		            	System.out.println("J2 JUGADA PERFECTA.");
		            	break;
		            	
		            } else {
		            	System.out.println("¿Quieres mas cartas jugador dos?");
		            	crupie=teclado.next();
					 	}
					}
			
				//SE RETIRA JUGADOR
				if (crupie.equals("no")) {
					System.out.println("Termina ronda.");
				//ENTRADA INCORRECTA
				} else if (!crupie.equals("no") && !crupie.equals("dame")) {
					System.err.println("ERROR: Sigue las reglas. Termina ronda.");
				}
		
					
				//COMPARA PUNTOS
				if (puntosJ1 <= 21 && puntosJ2 <= 21 ) {
						
					//GANA J1
					if(puntosJ1 > puntosJ2) {
				 	   System.out.println("\nGANA J1");
				 	   System.out.println("Puntos J1: "+puntosJ1);
				 	   System.out.println("Puntos J2: "+puntosJ2);

			 	   //GANA J2
				    } else if(puntosJ2 > puntosJ1) {
				 	   System.out.println("\nGANA J2");
					   System.out.println("Puntos J1: "+puntosJ1);
				 	   System.out.println("Puntos J2: "+puntosJ2);
				 	  
				 	//EMPATE DE LOS JUGADORES	   
				 	} else {
				 		System.out.println("\nEMPATE");
				 		System.out.println("Puntos J1: "+puntosJ1);
				 		System.out.println("Puntos J2: "+puntosJ2);
				 		
				 		}
					} 
		
					//PEDIR VOLVER A JUGAR
					System.out.println("\n¿Quieren volver a jugar? si o no");
					volverAlJuego = teclado.next();

					//REINICIA LA SUMA DE PUNTOS AL VOLVER AL JUEGO
					if (volverAlJuego.equals("si")) {		
						new J2();
						reiniciar = J2.BlackJackJ2();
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
