package MyBooks;

public class Revista extends Publicacion {

	private static final String MENSAJE_CABECERA = "\nDATOS REVISTA\n=============\n";

	public Revista(String titulo, int numPags, boolean formatoDigital, double precio) {
		super(titulo, numPags, 1, formatoDigital, precio, 1);
	}

	@Override
	public void show() {
		System.out.println(MENSAJE_CABECERA);
		super.show();
	}
}
