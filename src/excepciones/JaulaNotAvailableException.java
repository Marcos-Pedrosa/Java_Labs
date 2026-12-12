package excepciones;

public class JaulaNotAvailableException extends JaulaException {

	private static final long serialVersionUID = 1L;

	public JaulaNotAvailableException() {
		super("La jaula no está disponible");
	}
}
