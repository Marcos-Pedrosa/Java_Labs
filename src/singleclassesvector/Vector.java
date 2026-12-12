package singleclassesvector;

public class Vector {

	// Propiedades
	
	int x;
	
	int y;
	
	// Constructores
	
	public Vector() {
		this(0, 0);
	}
	
	public Vector (int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public Vector(int valor) {
		this(valor,valor);
	}
	
	public Vector(Vector CopiaVector) {
		this.x = CopiaVector.x;
		this.y = CopiaVector.y;
	}
	
	
	// Métodos
	
	public void show() {
		System.out.printf("Vector de coordenadas (%d, %d)", x, y);
	}
	
	
	
	public Vector suma(Vector v) {
		return new Vector (this.x + v.x, this.y + v.y);
	}
	
	
	public Vector resta(Vector v) {
		return new Vector(this.x - v.x, this.y - v.y);
	}
	
	
	public Vector opera(Vector v, char operacion) {
		Vector resultado;
		
		if (operacion == '+') {
			resultado = suma(v);
		}else if (operacion == '-') {
			resultado = resta(v);
		}else{
			System.out.println("Operación inválida");
			return null;
		}
		
		System.out.printf("(%d, %d) %c (%d, %d) = (%d, %d)\n",
				this.x , this.y,
				operacion,
				v.x , v.y,
				resultado.x , resultado.y);
		
		return resultado;
		

	}
	
	public Vector prod(int n) {
		boolean fueraDeLimites = (long)x * n > Integer.MAX_VALUE ||
				(long)x * n < Integer.MIN_VALUE ||
				(long)y * n > Integer.MAX_VALUE ||
				(long)y * n < Integer.MIN_VALUE;
				
				if (fueraDeLimites) {
					return null;
				}else {
					return new Vector(x * n, y * n);
				}
			
	}
	
	
	public Vector opera(int n) {
		Vector resultado = prod(n);
		
		if (resultado == null) {
			System.out.println("Operación fuera de los límites de int");
			return null;
		}
		
		System.out.printf("(%d) * (%d, %d) = (%d, %d)\n",
				n
				,this.x , this.y,
				resultado.x , resultado.y);
		
		return resultado;
	}
	
}
