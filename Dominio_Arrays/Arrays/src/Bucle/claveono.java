package Bucle;

import java.util.Scanner;
public class claveono {

	public static void main(String[] args) {
		
		try (Scanner entrada = new Scanner (System.in)) {
			int num1 = 0;
			int num2;
 
			System.out.println("Di un numero:");
			num1 = entrada.nextInt();
 
			System.out.println("Di un numero:");
			num2 = entrada.nextInt();
 
			for (int i = num1; i < num2+1; i++) {
				System.out.println(num1);

				num1 = num1 + 1;
 
			}
		}
		}
 
	}