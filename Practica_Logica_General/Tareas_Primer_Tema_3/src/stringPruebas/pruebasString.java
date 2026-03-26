package stringPruebas;

public class pruebasString {

	public static void main(String[] args) {
		String largo = "Hola como estas, pos esta,estoy muy bien.";
		
//		System.out.println("La primera letra es: "+largo.charAt(0));//Busca la letra de dicha posicion
//		
//		int inicio = 20;
//		System.out.println("Parte de la oracion "+largo.substring(inicio)); //busca lugar exacto del String
//		System.out.println("A ver? "+largo.strip());//Une las el String
		
		char busqueda = 'y';
		System.out.println(largo.indexOf(busqueda));//Primera "y"
		System.out.println(largo.indexOf(busqueda,largo.indexOf(busqueda)+1)); //Segunda "y"
	}

}
