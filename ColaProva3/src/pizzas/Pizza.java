package pizzas;


public abstract class Pizza { // abstract: não dá para criar "uma pizza genérica"
	private String nome;
	private double precoBase;

	public Pizza(String nome, double precoBase) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Nome deve ser informado");
		}
		if (precoBase <= 0) {
			throw new IllegalArgumentException("Preço base deve ser maior que zero");
		}
		this.nome = nome;
		this.precoBase = precoBase;
	}

	public String getNome() {
		return nome;
	}

	public double getPrecoBase() {
		return precoBase;
	}

	public abstract double calcularPreco(); // sem corpo: cada subclasse implementa
}
