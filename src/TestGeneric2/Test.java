package TestGeneric2;

public class Test {
	public static void main(String[] args) {
		
		Trio<String, String, Integer> t1 = 
				new Trio <String, String, Integer>("Alex", "Dominguez", 23 );
		
		System.out.println(t1);
		
	}
}
