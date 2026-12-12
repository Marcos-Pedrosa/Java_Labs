package TurismoApp;

public class Apartamento extends Alojamiento {

	private static final double TASA_LIMPIEZA = 30;

	public Apartamento(String nombre, String ciudad, int numHabitaciones, double precioPorNoche) {
		super(nombre, ciudad, numHabitaciones, precioPorNoche);
	}

	/** Se añade una tasa de limpieza fija por reserva. */
	@Override
	public double precioTotal(int habitaciones, int noches) {
		return habitaciones * noches * getPrecioPorNoche() + TASA_LIMPIEZA;
	}
}
