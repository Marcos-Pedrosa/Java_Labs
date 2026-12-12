package enumerados1;

public class Test {

	public static void main(String[] args) {

		Mes[] todos = Mes.values();
		for (Mes meses : todos) {
			meses.saluda();
			
		}
		
		
		
	}

}
