package stringPruebas;

import java.util.Scanner;

public class ejerciciosString {
	/*Dado una funcion que recibe un String y devuelva el numero de palabras, y 
	 * una segunda funcion que devuelda la media de la funcion de las palabras.*/
	public static void main(String[] args) {
//		int nPalabras = contadorPalabras("Hola como estas, no va.");
//		System.out.println(nPalabras);
		
//		contraseñaUsuario();
		
//		System.out.print(camelCase("hola que tal"));
	}
	
	public static int contadorPalabras (String palabra) {
		return palabra.split(" ").length;
	}
	
	public static String camelCase (String frase) {
	
		String resultado = "";
		
		//sacar las palabras que tienes
		String[] palabras = frase.split(" ");
		
		//ASUMO QUE SE LA LETRA
			//Hacer esto por cada palabra
		for (int i = 0; i < palabras.length; i++) {
			String unaPalabra = palabras[i];
			String nuevaPalabra = "";
			//primera letra de la palabra y ponerla en mayuscula
			nuevaPalabra += unaPalabra.toUpperCase().charAt(0);
			//nuevaPalabra = nuevaPalabra + unaPalabra.toUpperCase().charAt(0);
			nuevaPalabra += unaPalabra.substring(1).toLowerCase();
			//y el resto en minusculas	
			resultado += nuevaPalabra;
		}
		
		//SUMO QUE TENGO TODA EN MAYUSCULAS
			//Juntar los espacios
		return resultado;
	}
	public static void contraseñaUsuario() {
		Scanner teclado = new Scanner (System.in);	
		
		String dadaContraseña = null;
		int intentos = 0;
		int limiteIntentos = 3;
		boolean entradaIncorrecta = true;
		String contraseñaUsu = "Michael";
		
		do {
			
			System.out.println("¿Escribe tu contraseña?");
			dadaContraseña = teclado.next();
			
			if (dadaContraseña.equals(contraseñaUsu)) {
				entradaIncorrecta = false;
				System.out.println("Contraseña correcta.");
				
				} else {
					System.err.println("Contraseña incorrecta.");
					intentos++;
				}
			} while (entradaIncorrecta && intentos < limiteIntentos);
		
			if (entradaIncorrecta && intentos == limiteIntentos) {
				System.out.println("Has agotado tus intentos. Intentos: "+intentos+".");
		
			} 
		}
}
