package interfaces_funcionales1;

public class Test {
	
	

	public static void main(String[] args) {
		
		ComparaDosStrings cadenasIguales = (x, y) -> x.equals(y);
		System.out.println(cadenasIguales.comparar("Hola", "Hola"));
		
		ComparaDosStrings contieneParametro = (String x, String y) -> {return x.contains(y);};
		System.out.println(contieneParametro.comparar("Hola buenas tardes", "Hola"));
		
		ComparaDosStrings menosDeTresCaracteres = (String x, String y) -> {return x.length() < 3 && y.length() < 3; };
		System.out.println(menosDeTresCaracteres.comparar("Si", "No"));
		
		ComparaDosStrings empiezaPorA = (String x, String y) -> {return x.toLowerCase().startsWith(y.toLowerCase()); };
		System.out.println(empiezaPorA.comparar("aola", "A"));
			
		ComparaDosStrings terminaEnPunto = (String x, String y) -> {return x.endsWith(y); };
		System.out.println(terminaEnPunto.comparar("Hola.", "."));
		
		ComparaDosStrings empiezaPorCaracterDeterminado = (String x, String y) -> {return x.startsWith(y); };
		System.out.println(empiezaPorCaracterDeterminado.comparar("#Hola", "#"));
		
	}

}
