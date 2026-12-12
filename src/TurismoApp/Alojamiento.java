package TurismoApp;

public abstract class Alojamiento {

	private static long nextId = 0;

	private final long id;
	private final String nombre;
	private final String ciudad;
	private final int numHabitaciones;
	private final double precioPorNoche;
	private int habitacionesDisponibles;

	public Alojamiento(String nombre, String ciudad, int numHabitaciones, double precioPorNoche) {
		this.id = nextId++;
		this.nombre = nombre;
		this.ciudad = ciudad;
		this.numHabitaciones = numHabitaciones;
		this.habitacionesDisponibles = numHabitaciones;
		this.precioPorNoche = precioPorNoche;
	}

	public long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getCiudad() {
		return ciudad;
	}

	public int getHabitacionesDisponibles() {
		return habitacionesDisponibles;
	}

	public double getPrecioPorNoche() {
		return precioPorNoche;
	}

	public boolean isCompleto() {
		return habitacionesDisponibles == 0;
	}

	/** Reserva n habitaciones; devuelve false si no hay suficientes. */
	public boolean reservar(int n) {
		if (n <= 0 || n > habitacionesDisponibles) {
			return false;
		}
		habitacionesDisponibles -= n;
		return true;
	}

	/** Libera n habitaciones; devuelve false si se pretende liberar más de las reservadas. */
	public boolean liberar(int n) {
		if (n <= 0 || habitacionesDisponibles + n > numHabitaciones) {
			return false;
		}
		habitacionesDisponibles += n;
		return true;
	}

	/** Precio total de una estancia; cada tipo de alojamiento aplica sus propias reglas. */
	public abstract double precioTotal(int habitaciones, int noches);

	public void show() {
		System.out.printf("[%d] %s (%s) en %s - %d/%d habitaciones libres, %.2f€/noche\n",
				id, nombre, getClass().getSimpleName(), ciudad,
				habitacionesDisponibles, numHabitaciones, precioPorNoche);
	}
}
