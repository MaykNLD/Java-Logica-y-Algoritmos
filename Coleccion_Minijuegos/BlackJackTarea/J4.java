package BlackJackTarea;

import java.util.Random;
import java.util.Scanner;

public class J4 {

	/*1ºConseguir que funcione como el blackjack pedir carta hasta que te pases de 21 o hasta que digas no *ACABADO*
	2º punto para 4 jugadores(opcional) *ACABADO*
	3º Como hacer que el 11 tenga 3 posibilidades de salir(opcional)*/
	
	public static boolean BlackJackJ4() {
		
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
	//JUGADOR TRES
	int cicloJ3 = 0;
	int cartasJ3 = 0;
	int puntosJ3 = 0;
	//JUGADOR CUATRO
	int cicloJ4 = 0;
	int cartasJ4 = 0;
	int puntosJ4 = 0;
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
						
				//SE RETIRA JUGADOR
				} if (crupie.equals("no")) {
					System.out.println("Paso al siguiente jugador.");
				//ERROR DE ENTRADA
				} else if (!crupie.equals("no")) {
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
				
				//JUGADOR SE RETIRA
				}  if (crupie.equals("no")) {
					System.out.println("Paso al siguiente jugador.");
				//ERROR DE ENTRADA
				} else if (!crupie.equals("no")) {
			    	System.err.println("ERROR: Sigue las reglas. Paso a siguiente jugador.");
				}
				
				//TURNO JUGADOR TRES
				System.out.println("\n¿Jugador 3 quieres cartas? Solo escribe dame o no.");
				crupie = teclado.next();
				
				while (crupie.equals("dame")) {
					for(cicloJ3 = 0; cicloJ3 < 1; cicloJ3++){ //CARTAS ALEATORIAS
						
						cartasJ3 = numeroAleatorio.nextInt(11)+1; 
						
						if (cartasJ3 == 11) { //CARTA J
							cartasJ3 = cartasJ3 - 1;
						}
						else if (cartasJ3 == 12) { //CARTA Q
							cartasJ3 = cartasJ3 - 2;
						}
						else if (cartasJ3 == 13) { //CARTA K
							cartasJ3 = cartasJ3 - 3;
						}
						
						puntosJ3 = puntosJ3 + cartasJ3;	//SUMA DE PUNTOS
								
						System.out.println("Cartas jugador 3: "+puntosJ3);
						}
						if (puntosJ3 > 21) {
							System.out.println("J2 perdido");  
							break;
						
						} else if (puntosJ3 == 21) {
							System.out.println("J2 JUGADA PERFECTA.");
							break;
		            	
						} else {
							System.out.println("¿Quieres mas cartas jugador tres?");
							crupie=teclado.next();
					 	}		
				
				//JUGADOR SE RETIRA
				}  if (crupie.equals("no")) {
					System.out.println("Paso al siguiente jugador.");
				//ERROR DE ENTRADA
				} else if (!crupie.equals("no")) {
			    	System.err.println("ERROR: Sigue las reglas. Paso a siguiente jugador.");
				}
				
				//TURNO JUGADOR CUATRO
				System.out.println("\n¿Jugador 4 quieres cartas? Solo escribe dame o no.");
				crupie = teclado.next();
					
				while (crupie.equals("dame")) {
					for(cicloJ4 = 0; cicloJ4 < 1; cicloJ4++){ //CARTAS ALEATORIAS
						
						cartasJ4 = numeroAleatorio.nextInt(11)+1; 
						
						if (cartasJ4 == 11) { //CARTA J
							cartasJ4 = cartasJ4 - 1;
						}
						else if (cartasJ4 == 12) { //CARTA Q
							cartasJ4 = cartasJ4 - 2;
						}
						else if (cartasJ4 == 13) { //CARTA K
							cartasJ4 = cartasJ4 - 3;
						}
						
						puntosJ4 = puntosJ4 + cartasJ4; //SUMA DE PUNTOS	
								
						System.out.println("Cartas jugador 4: "+puntosJ4);
						}
						if (puntosJ4 > 21) {
							System.out.println("J2 perdido");  
							break;
					
						} else if (puntosJ4 == 21) {
							System.out.println("J2 JUGADA PERFECTA.");
							break;
	            	
						} else {
							System.out.println("¿Quieres mas cartas jugador cuatro?");
							crupie=teclado.next();
						}	
					
				//SE RETIRA JUGADOR
				}  if (crupie.equals("no")) {
					System.out.println("Termino ronda.");
				//ERROR DE ENTRADA
				} else if (!crupie.equals("no")) {
			    	System.err.println("ERROR: Sigue las reglas. Termina ronda.");
				}
				
				//COMPARA PUNTOS
				if (puntosJ1 <= 21 && puntosJ2 <= 21 && puntosJ3 <= 21 && puntosJ4 <= 21) {
					
					//COMPARA PUNTO JUGADOR 1
					if(puntosJ1 > puntosJ2 && puntosJ1 > puntosJ3 && puntosJ1 > puntosJ4) {
			 		   System.out.println("\nGANA J1");
			 		   System.out.println("Puntos J1: "+puntosJ1);
			 		   System.out.println("Puntos J2: "+puntosJ2);
			 		   System.out.println("Puntos J3: "+puntosJ3);
			 		   System.out.println("Puntos J4: "+puntosJ4);

			 	   //COMPARA PUNTO JUGADOR 2
			 	   } else if(puntosJ2 > puntosJ1 && puntosJ2 > puntosJ3 && puntosJ2 > puntosJ4) {
			 		   System.out.println("\nGANA J2");
			 		   System.out.println("Puntos J1: "+puntosJ1);
			 		   System.out.println("Puntos J2: "+puntosJ2);
			 		   System.out.println("Puntos J3: "+puntosJ3);
			 		   System.out.println("Puntos J4: "+puntosJ4);

			 	   //COMPARA PUNTO JUGADOR 3  
			 	   } else if(puntosJ3 > puntosJ1 && puntosJ3 > puntosJ2 && puntosJ3 > puntosJ4) {
			 		   System.out.println("\nGANA J3");
			 		   System.out.println("Puntos J1: "+puntosJ1);
			 		   System.out.println("Puntos J2: "+puntosJ2);
			 		   System.out.println("Puntos J3: "+puntosJ3);
			 		   System.out.println("Puntos J4: "+puntosJ4);

			 	   //COMPARA PUNTO JUGADOR 4
			 	   } else if(puntosJ4 > puntosJ1 && puntosJ4 > puntosJ2 && puntosJ4 > puntosJ3) {
			 		   System.out.println("\nGANA J4");
			 		   System.out.println("Puntos J1: "+puntosJ1);
			 		   System.out.println("Puntos J2: "+puntosJ2);
			 		   System.out.println("Puntos J3: "+puntosJ3);
			 		   System.out.println("Puntos J4: "+puntosJ4);
			 		   
			 	   //EMPATE DE LOS JUGADORES	   
			 	   } else {
			 		   System.out.println("\nEMPATE");
			 		   System.out.println("Puntos J1: "+puntosJ1);
			 		   System.out.println("Puntos J2: "+puntosJ2);
			 		   System.out.println("Puntos J3: "+puntosJ3);
			 		   System.out.println("Puntos J4: "+puntosJ4);
			 		   break;
			 	   }
				} 
	
				//PEDIR VOLVER A JUGAR
				System.out.println("\n¿Quieren volver a jugar? si o no");
				volverAlJuego = teclado.next();

				//REINICIA LA SUMA DE PUNTOS AL VOLVER AL JUEGO
				if (volverAlJuego.equals("si")) {		
					new J4();
					reiniciar = J4.BlackJackJ4();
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
