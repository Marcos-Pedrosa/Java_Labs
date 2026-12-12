package excepciones;

public class PuertaAtascadaException extends JaulaException {

	private static final long serialVersionUID = 1L;

	public PuertaAtascadaException() {
		super("La puerta de la jaula está atascada");
	}
}
