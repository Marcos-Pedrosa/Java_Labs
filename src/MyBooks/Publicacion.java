package MyBooks;

public abstract class Publicacion implements CanRead {

	private static long nextId = 0;

	private final long id;
	private final String titulo;
	private final int numPags;
	private final int pagInicial;
	private final boolean formatoDigital;
	private final double precio;
	private int pagActual;
	private boolean leido;

	public Publicacion(String titulo, int numPags, int pagInicial,
			boolean formatoDigital, double precio, int pagActual) {
		this.id = nextId++;
		this.titulo = titulo;
		this.numPags = numPags;
		this.pagInicial = pagInicial;
		this.formatoDigital = formatoDigital;
		this.precio = precio;
		this.pagActual = pagActual;
		this.leido = false;
	}

	public static long getNextId() {
		return nextId;
	}

	public long getId() {
		return id;
	}

	public String getTitulo() {
		return titulo;
	}

	public double getPrecio() {
		return precio;
	}

	@Override
	public String toString() {
		return String.format("Publicación \"%s\" con %d páginas y precio %.2f €", titulo, numPags, precio);
	}

	public void show() {
		System.out.println("Título: " + titulo);
		System.out.println("Id: " + id);
		System.out.println("Páginas: " + numPags);
		System.out.println("Página inicial: " + pagInicial);
		System.out.println("Página actual: " + pagActual);
		System.out.println("Formato digital: " + formatoDigital);
		System.out.println("Leído: " + leido);
	}

	public static void showStatic(Publicacion publicacion) {
		publicacion.show();
	}

	/**
	 * Lee una página. Si {@code silenciosamente} es false se muestra cada página
	 * leída; al llegar a la última se avisa siempre y la publicación queda como leída.
	 */
	@Override
	public void leePagina(boolean silenciosamente) {
		if (leido) {
			System.out.println("\"" + titulo + "\" ya está leída por completo.");
			return;
		}

		if (pagActual < numPags) {
			pagActual++;
		}

		if (pagActual == numPags) {
			leido = true;
			System.out.println("Última página (" + pagActual + ") leída de la publicación " + titulo);
		} else if (!silenciosamente) {
			System.out.println("Página " + pagActual + " leída de la publicación " + titulo);
		}
	}
}
