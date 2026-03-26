package dam1b.hundirLaFlota;

public class Main {

	public static void main(String[] args) {
		char[][] miTablero = HLFNombreApellido.creaTablero(10, 'x');
		HLFNombreApellido.ponerBarco(miTablero, 2, 4, 3, true);//Coloca barcos
//		HLFNombreApellido.disparaCasilla(miTablero, 2, 4);//Acierta tiro
//		HLFNombreApellido.disparaCasilla(miTablero, 3, 4);//Falla tiro
		//HLFNombreApellido.disparaCasilla(miTablero, 0, 0);//Null '?'
		mostrarArray(miTablero);
	}
	
	public static void mostrarArray(char[][] matriz) {
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
			}
	}

}
