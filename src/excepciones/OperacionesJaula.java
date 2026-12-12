package excepciones;

public class OperacionesJaula {

	private Jaula jaula;
	
	
	

	public OperacionesJaula(Jaula jaula) throws JaulaNotAvailableException, PuertaAtascadaException {
		if(jaula == null)
			throw new JaulaNotAvailableException();
		if (jaula.isPuertaAtascada() == true)
			throw new PuertaAtascadaException();
		
		this.jaula = jaula;
	}
	
	public int contarPajaros() {
		return jaula.contarPajaros();
		
		
	}
	
	public void metePajaro(Pajaro pajaro) throws EspacioInsuficienteException {
		jaula.metePajaro(pajaro);
		
	}
	
	
	// Pajaro sacaPajaro: saca un pájaro
	
	
	public Pajaro sacaPajaro() {
		if(jaula.hayPajaros()) {
			return jaula.salePajaro();
		}else
			return null;
		
	}
	
	public void close() throws PuertaAtascadaException {
		jaula.cerrarPuerta();
	}
	
	
	
	
	
	
	
	
	
	
}
