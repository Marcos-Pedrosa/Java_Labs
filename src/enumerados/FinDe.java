package enumerados;

public enum FinDe {
	
	// Literales
	
	VI(5, "Viernes"), 
	SA(6, "Sabado"), 
	DO(7, "Domingo");
	
	private int numDia;
	private String nombreCompleto;
	
	
	
	private FinDe(int numDia, String nombreCompleto) {
		this.numDia = numDia;
		this.nombreCompleto = nombreCompleto;
	}



	public int getNumDia() {
		return numDia;
	}



	public String getNombreCompleto() {
		return nombreCompleto;
	}
	
	
	
	
	
	// Para referirme a uno de los enums
	//FinDe.SA
	


}
