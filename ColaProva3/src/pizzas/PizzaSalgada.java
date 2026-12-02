package pizzas;


public class PizzaSalgada extends Pizza {
	private double valorBorda; // 0 quando não há borda recheada

	public PizzaSalgada(String nome, double precoBase, double valorBorda) {
		super(nome, precoBase); // primeira linha: inicializa a parte da superclasse
		if (valorBorda < 0) {
			throw new IllegalArgumentException("Valor da borda não pode ser negativo");
		}
		this.valorBorda = valorBorda;
	}

	public double getValorBorda() {
		return valorBorda;
	}

	@Override
	public double calcularPreco() {
		return getPrecoBase() + valorBorda; // atributo private da mãe: use o getter
	}
}
