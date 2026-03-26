package Bucle;

import java.util.Scanner;
public class clave {


	public static void main(String[] args) {
		int claveprograma=1234;
		int claveusuario;
		Scanner pantalla = new Scanner (System.in);
		do
		{
			System.out.println ("Introduzca una clave");
			claveusuario=pantalla.nextInt();
			if (claveusuario != claveprograma)
			{
				System.out.println("Fallaste");
			}
		}
		while (claveusuario != claveprograma);
		System.out.println("Por fin has acertado!!!");
		pantalla.close();
	}
}

