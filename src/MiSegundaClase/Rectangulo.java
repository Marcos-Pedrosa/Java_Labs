package MiSegundaClase;

public class Rectangulo {

	public static int nextId = 1;

	private int id;
	private int base;
	private int altura;
	private String color;

	public Rectangulo(int base, int altura, String color) {
		id = nextId++;
		this.base = base;
		this.altura = altura;
		this.color = color;
	}

	public Rectangulo(int base, int altura) {
		this(base, altura, "blanco");
	}

	public Rectangulo() {
		this(1, 1);
	}

	public int getId() {
		return id;
	}

	public int getBase() {
		return base;
	}

	public int getAltura() {
		return altura;
	}

	public String getColor() {
		return color;
	}

	public int superficie() {
		return getBase() * getAltura();
	}

	public int perimetro() {
		return 2 * getBase() + 2 * getAltura();
	}

	public void show() {
		System.out.printf("%d, %d, %s, %d, super:%d, perim:%d\n",
				getBase(), getAltura(), getColor(), getId(), superficie(), perimetro());
	}

	public static void main(String[] args) {
		new Rectangulo(5, 5, "rosa").show();
		new Rectangulo(5, 5).show();
		new Rectangulo().show();

		System.out.printf("Rectángulos creados: %d\n", nextId - 1);
	}
}
