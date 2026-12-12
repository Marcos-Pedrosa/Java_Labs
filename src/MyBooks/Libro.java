package MyBooks;

public class Libro extends Publicacion {

	private static final String MENSAJE_CABECERA = "\nDATOS LIBRO\n=============\n";

	private String autor;

	public Libro(String titulo, String autor, int numPags, int pagInicial,
			boolean formatoDigital, double precio) {
		super(titulo, numPags, pagInicial, formatoDigital, precio, pagInicial);
		this.autor = autor;
	}

	@Override
	public void show() {
		System.out.println(MENSAJE_CABECERA);
		System.out.println("Autor: " + autor);
		super.show();
	}
}
