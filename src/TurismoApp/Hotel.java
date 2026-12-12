package TurismoApp;

public class Hotel extends Alojamiento {

	private final int estrellas;

	public Hotel(String nombre, String ciudad, int numHabitaciones, double precioPorNoche, int estrellas) {
		super(nombre, ciudad, numHabitaciones, precioPorNoche);
		this.estrellas = estrellas;
	}

	/** El desayuno se cobra aparte: 8€ por habitación y noche en hoteles de 4 o más estrellas. */
	@Override
	public double precioTotal(int habitaciones, int noches) {
		double desayuno = estrellas >= 4 ? 8 : 0;
		return habitaciones * noches * (getPrecioPorNoche() + desayuno);
	}
}
