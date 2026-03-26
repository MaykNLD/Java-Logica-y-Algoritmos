package tableroArr;

import java.util.Arrays;

public class tableroLiga {

	public static char[][] tableroL (int ncompetidores) {
		char[][] tableroLiga = null;
		
		if (ncompetidores > 0) {
			tableroLiga = new char[ncompetidores][ncompetidores];
			for (int i = 0; i < tableroLiga.length; i++) {
				for (int j = 0; j < tableroLiga[i].length; j++) {
//					if (i == j) {
//						tableroLiga[i][j] = 'x';
//					} else {
//						tableroLiga[i][j] = '\s';
//					}
					
					tableroLiga[i][j] = (i==j)?'x':'\s';
				}
			}
		}
		return tableroLiga;
	}
	
	public static void main(String[] args) {
		char[][] miTablero = tableroL(5); 
		for (int i = 0; i < miTablero.length; i++) 
			System.out.println(Arrays.toString(miTablero[i]));
	
	}

}
