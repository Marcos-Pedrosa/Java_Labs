package excepciones;

public class Test {

	public static void main(String[] args) {

		// Jaula nula: el constructor de OperacionesJaula lanza JaulaNotAvailableException
		try {
			new OperacionesJaula(null);
		} catch (JaulaException e) {
			System.out.println("Error: " + e.getMessage());
		}

		// Llenamos una jaula hasta que no quede sitio
		Jaula jaula = new Jaula();
		try {
			OperacionesJaula op = new OperacionesJaula(jaula);
			while (true) {
				op.metePajaro(new Pajaro());
			}
		} catch (EspacioInsuficienteException e) {
			System.out.println("Error: " + e.getMessage() + " -> " + jaula);
		} catch (JaulaException e) {
			System.out.println("Error inesperado: " + e.getMessage());
		}

		// Una jaula con la puerta atascada no se puede cerrar
		jaula.estropearPuerta();
		try {
			new OperacionesJaula(jaula);
		} catch (PuertaAtascadaException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (JaulaException e) {
			System.out.println("Error inesperado: " + e.getMessage());
		}
	}
}
