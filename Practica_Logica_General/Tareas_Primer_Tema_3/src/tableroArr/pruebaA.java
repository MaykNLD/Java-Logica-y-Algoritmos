package tableroArr;

public class pruebaA {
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
		
		boolean barcoPonido = false;
		
		boolean inicialDentro = casillaDentro(tablero, filaInicio, columaInicio);
		
		int filaFinal = (!esVertical)?filaInicio : filaInicio+longitud-1;
		int columaFinal = (esVertical)?columaInicio : columaInicio+longitud-1;
		
		boolean finalDentro = casillaDentro(tablero, filaFinal, columaFinal);
		
		boolean seguirComprobando = true;
		if (inicialDentro && finalDentro) {
			
			for (int i = filaInicio-1; i <= filaFinal+1; i++) {
				for (int j = columaInicio-1; j < columaFinal+1; j++) {
					if (casillaDentro(tablero, i, j)) {
						if (tablero[i][j] == 'b') {
							seguirComprobando= false;
							break;
						}
					} 
				}
				if (!seguirComprobando) {
					break;
				}
				if (seguirComprobando) {
					
				}
			}
			
		} 
		
		return barcoPonido; 
	
	}
	
	public static boolean casillaDentro(char[][] tablero, int fila, int columna) {
		boolean filaDentro = fila >= 0 && fila < tablero.length;
		boolean columnaDentro = columna >= 0 && columna < tablero[0].length;
		
		return filaDentro && columnaDentro;
	}

	public static char[][] disparaCasilla(char [][]tablero, int fila, int columna){
		
		if (fila <=  0 || columna <= 0 || fila > tablero.length|| columna > tablero.length) {
			tablero[0][0] = '?';
			
		} else {
			for(int i = 0; i < tablero.length; i++) {
				for(int j = 0; j < tablero[i].length; j++) {
					
					if (tablero[fila][columna] == 'x') { //Disparo fallido
						tablero[fila][columna] = 'a';
					} 
			
					if (tablero[fila][columna] == 'b') { //Disparo acertado a Barco
						tablero[fila][columna] = 't';
					}	
//					if (tablero[fila][columna] == 't') { //Hundir flota
//						while(tablero[fila][columna] == 't') {
//					
//					}
//			
				}
			}
		}
		
		return tablero;
	}
	
	public static void main(String[] args) {
		
		char[][] miTablero = creaTablero(8, 'x');
		ponerBarco(miTablero, 2, 2, 2, false);
		disparaCasilla(miTablero, 0, 5);//le da a agua
		disparaCasilla(miTablero, 2, 3);//le da al barco
//		disparaCasilla(miTablero, 2, 4);//le da al barco
//		ponerBarco(miTablero, 1, 1, 2, true);
//		ponerBarco(miTablero, 4, 3, 4, false);

		mostrarArray2D.mostrarArray(miTablero);
	}
}
