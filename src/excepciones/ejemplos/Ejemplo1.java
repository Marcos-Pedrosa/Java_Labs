package excepciones.ejemplos;


class AException extends Exception {

	private static final long serialVersionUID = 1L;
	
	
}

class BException extends AException {

	private static final long serialVersionUID = 1L;
	
	
}


class CException extends AException {

	private static final long serialVersionUID = 1L;
	
	
}


public class Ejemplo1 {
	
	
	

	public static void main(String[] args){

		try {
			throw new CException();
		} catch (AException e) {

		}
		
		
		
		
		
		
	}

}
