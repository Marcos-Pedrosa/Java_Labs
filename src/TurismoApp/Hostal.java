package TurismoApp;

public class Hostal extends Alojamiento {

	public Hostal(String nombre, String ciudad, int numHabitaciones, double precioPorNoche) {
		super(nombre, ciudad, numHabitaciones, precioPorNoche);
	}

	/** Descuento del 10% a partir de 3 noches. */
	@Override
	public double precioTotal(int habitaciones, int noches) {
		double total = habitaciones * noches * getPrecioPorNoche();
		return noches >= 3 ? total * 0.9 : total;
	}
}
