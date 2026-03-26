package tableroArr;

import java.util.Arrays;

public class prueba {
	public static char[][] creaTablero(int fila, int columna, char relleno) {
		
		char[][] tabla = null;
		tabla = new char[fila][columna];
        
		if(fila <= 0||columna <= 0||relleno != 'a'&& relleno != 'b'||relleno == ' ') {
			return tabla;
		} else {
			for(int i = 0; i < tabla.length; i++){
	            for(int j = 0; j < tabla[i].length; j++){
	                tabla[i][j] = relleno;
	            }
	        }
		}
		return tabla;
	}
	
	public static char[][] creaTablero(int lado, char relleno) {
		
		return creaTablero(lado, lado, relleno);
	}

	public static char[][] ponerBarco(char[][] tablero, int filaInicio, int columaInicio, int longitud, boolean esVertical) {
		char[][] tabla = tablero;
		
		tabla = new char [filaInicio][columaInicio];
		
		for (int i = 0; i < filaInicio; i++) {
			for (int j = 0; j < columaInicio; j++) {
				tabla[i][j] ='b';
			}
		}
		
		for (int i = 0; i < tabla.length; i++) {
			for (int j = 0; j < tabla[i].length; j++) {
				tabla[i][j] ='b';
			}
		}
		
		return tablero;
	}
	
	public static void main(String[] args) {
		
		char[][] miTablero = creaTablero(4, 'a');
		char[][] correcto = ponerBarco(miTablero, 1, 2, 2, false);
		for (int i = 0; i < correcto.length; i++) {
			System.out.println(Arrays.toString(correcto[i]));
		}
	}
}
	