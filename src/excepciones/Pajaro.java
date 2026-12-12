package excepciones;

public class Pajaro {


		private static int nextId = 1;
		private int id;
		
		
		public Pajaro() {
			this.id = nextId++;
		}


		@Override
		public String toString() {
			return "P-" + id;
		}
		
		
		
		
		
		
		
		
		
	
	

}
