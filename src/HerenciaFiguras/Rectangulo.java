package HerenciaFiguras;

public class Rectangulo extends Figura {

	protected double base;
	protected double altura;

	public Rectangulo(String color, double base, double altura) {
		super(color);
		this.base = base;
		this.altura = altura;
	}

	@Override
	public double getArea() {
		return base * altura;
	}

	@Override
	public double getPerimetro() {
		return (base + altura) * 2;
	}
}
