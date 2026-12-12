package enumerados;

public class Test {

	public static void main(String[] args) {

		FinDe dia1 = FinDe.SA;
		FinDe dia2 = FinDe.DO;
		FinDe dia3 = FinDe.VI;
		FinDe dia4 = FinDe.SA;

	System.out.println(dia3.ordinal());
	
	
	System.out.println(dia1.name());
	System.out.println(dia1.toString());
	System.out.println(dia2.compareTo(dia1));
	
	System.out.println("------------");
	FinDe[] todos = FinDe.values();
	
	for (FinDe uno : todos) {
		System.out.println(uno);
	}
	
	
	
	
	
	
	}

}
