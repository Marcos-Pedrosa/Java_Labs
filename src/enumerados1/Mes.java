package enumerados1;

public enum Mes {

	
	ENE(1, "Enero", 31),
	FEB(2, "Febrero", 28),
	MAR(3, "Marzo", 31),
	ABR(4, "Abril", 30),
	MAY(5, "Mayo", 31),
	JUN(6, "Junio", 30),
	JUL(7, "Julio", 31),
	AGO(8, "Agosto", 31),
	SEP(9, "Septiembre", 30),
	OCT(10, "Octubre", 31),
	NOV(11, "Noviembre", 30),
	DIC(12, "Diciembre", 31);
	


	private int num = 1;
	private String nombre;
	private int numDias;
	
	
	private Mes(int num, String nombre, int numDias) {
		this.num = num;
		this.nombre = nombre;
		this.numDias = numDias;
	}
	
	
	public int getNum() {
		return num;
	}


	public String getNombre() {
		return nombre;
	}


	public int getNumDias() {
		return numDias;
	}

	
	public void saluda() {
		System.out.printf("Numero de mes: %d, Nombre del mes: %s, Número de días del mes: %d.\n", num, nombre, numDias);
	}
	
	
	
}
