package pizzas;


public class PizzaDoce extends Pizza {
	private double valorCobertura;

	public PizzaDoce(String nome, double precoBase, double valorCobertura) {
		super(nome, precoBase);
		if (valorCobertura < 0) {
			throw new IllegalArgumentException("Valor da cobertura não pode ser negativo");
		}
		this.valorCobertura = valorCobertura;
	}

	public double getValorCobertura() {
		return valorCobertura;
	}

	@Override
	public double calcularPreco() {
		return getPrecoBase() + valorCobertura;
	}
}
