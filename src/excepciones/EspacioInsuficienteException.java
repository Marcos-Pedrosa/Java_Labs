package excepciones;

public class EspacioInsuficienteException extends JaulaException {

	private static final long serialVersionUID = 1L;

	public EspacioInsuficienteException() {
		super("No hay espacio en la jaula");
	}
}
