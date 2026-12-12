package HerenciaFiguras;

public class Cuadrado extends Figura {

	protected double lado;

	public Cuadrado(String color, double lado) {
		super(color);
		this.lado = lado;
	}

	@Override
	public double getArea() {
		return lado * lado;
	}

	@Override
	public double getPerimetro() {
		return lado * 4;
	}
}
