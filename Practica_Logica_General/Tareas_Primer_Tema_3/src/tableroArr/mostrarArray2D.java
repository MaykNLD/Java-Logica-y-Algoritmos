package tableroArr;

public class mostrarArray2D {
	
	public static void mostrarArray(char[][] miTablero) {
		for (int i = 0; i < miTablero.length; i++) {
			for (int j = 0; j < miTablero[i].length; j++) {
				System.out.print(miTablero[i][j] + " ");
			}
			System.out.println();
			}
	}
}
