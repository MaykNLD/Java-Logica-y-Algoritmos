package dam1b.hundirLaFlota;

import tableroArr.mostrarArray2D;

public class HLFNombreApellido {

	public static char[][] creaTablero(int fila, int columna, char relleno) {
	
		char[][] tabla = null;
		tabla = new char[fila][columna];
        
		if(fila <= 0||columna <= 0||relleno != 'x'&& relleno != 'b'&& relleno != 'a'||relleno == ' ') {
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

	public static boolean ponerBarco(char[][] tablero, int filaInicio, int columaInicio, int longitud, boolean esVertical) {
		char barco = 'b';
		
		if(filaInicio <= 0||columaInicio <= 0) {
				return null != null;
		} else {
			if(esVertical) {
				for(int i = filaInicio; i < filaInicio+longitud; i++) {
					tablero[i][columaInicio] = barco;
				}
			}else {
				for(int j = columaInicio; j < columaInicio+longitud; j++) {
					tablero[filaInicio][j] = barco;
				}
			}
		}
		
		return esVertical;	
	}

	public static char[][] disparaCasilla(char [][]tablero, int fila, int columna){
		
		if (fila > tablero.length|| columna > tablero.length ||fila > tablero.length && columna > tablero.length) {//NO FUNCIONA
			for(int i = 0; i < tablero.length; i++) {
				for(int j = 0; j < tablero[i].length; j++) {
					tablero[i][j] = '?';
				}
			}
		} else {
				for(int i = 0; i < tablero.length; i++) {
					for(int j = 0; j < tablero[i].length; j++) {
					
						if (tablero[fila][columna] == 'x') { //Disparo fallido
							tablero[fila][columna] = 'a';
						} 
			
						if (tablero[fila][columna] == 'b') { //Disparo acertado a Barco
							tablero[fila][columna] = 't';
						}	
//						if (tablero[fila][columna] == 't') { //Hundir flota
//							while(tablero.length != -1) {
//						
//						}
//						
//					}
				}
			}
		
		}
		return tablero;
	}


}