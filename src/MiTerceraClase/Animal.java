package MiTerceraClase;

public class Animal {

	private double precio;
	private String descripcion;
	private int cantidad;
	private String especie;
	private boolean oferta;
	private boolean animalDeAyuda;

	public Animal(double precio, String descripcion, int cantidad, String especie,
			boolean oferta, boolean animalDeAyuda) {
		this.precio = precio;
		this.descripcion = descripcion;
		this.cantidad = cantidad;
		this.especie = especie;
		this.oferta = oferta;
		this.animalDeAyuda = animalDeAyuda;
	}

	public Animal(double precio, String descripcion, int cantidad, String especie) {
		this(precio, descripcion, cantidad, especie, false, false);
	}

	public Animal(double precio, int cantidad, String especie) {
		this(precio, "Sin descripcion", cantidad, especie, false, false);
	}

	public void show() {
		System.out.printf("Precio: %.2f€, Descripción: %s, Cantidad: %d, Especie: %s, "
				+ "Oferta: %s, Es animal de ayuda? %s\n",
				precio, descripcion, cantidad, especie,
				oferta ? "Sí" : "No",
				animalDeAyuda ? "Sí" : "No");
	}

	public static void main(String[] args) {
		Animal[] animales = {
			new Animal(200, "Mediano y peludo", 3, "Terrier", false, false),
			new Animal(150, "Pequeño y activo", 5, "Chihuahua", true, false),
			new Animal(300, "Grande y tranquilo", 2, "Labrador", false, true),
			new Animal(100, "Muy cariñoso", 4, "Gato persa"),
			new Animal(50, 10, "Hamster")
		};

		for (Animal a : animales) {
			a.show();
		}
	}
}
