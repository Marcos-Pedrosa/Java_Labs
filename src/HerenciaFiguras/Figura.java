package HerenciaFiguras;

public abstract class Figura {

	private static final String SIN_COLOR = "no asignado";

	protected String color;

	public Figura(String color) {
		this.color = esColorValido(color) ? color : SIN_COLOR;
	}

	private static boolean esColorValido(String color) {
		return color != null && (color.equalsIgnoreCase("verde")
				|| color.equalsIgnoreCase("rojo")
				|| color.equalsIgnoreCase("azul")
				|| color.equalsIgnoreCase("amarillo"));
	}

	public String getColor() {
		return color;
	}

	/** Cambia el color solo si es válido; devuelve true si se ha cambiado. */
	public boolean cambiarColor(String nuevoColor) {
		if (!esColorValido(nuevoColor)) {
			return false;
		}
		this.color = nuevoColor;
		return true;
	}

	public abstract double getArea();

	public abstract double getPerimetro();

	public void show() {
		System.out.printf("La figura es un %s, de color %s, cuya area es %.2f y perímetro es %.2f.\n",
				getClass().getSimpleName(), color, getArea(), getPerimetro());
	}
}
