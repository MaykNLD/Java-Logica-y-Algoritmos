package Bucle;

import java.util.Scanner;
public class numerosumas {

	public static void main(String[] args) {
	     int num1, num2, suma;
	    
	     try (Scanner teclado = new Scanner( System.in )) {
			System.out.print( "Introduzca primer número: " );
	        num1=teclado.nextInt();

	        System.out.print( "Introduzca segundo número: " );
	        num2=teclado.nextInt();
		}

	        suma = num1 + num2;

	        System.out.println( "La suma de " + num1 + " más " + num2 + " es " + suma);
	    }
	}

