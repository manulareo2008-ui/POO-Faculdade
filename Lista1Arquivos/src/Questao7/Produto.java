package Questao7;
//PRODUTO: código (>0), qntDisponivel (>=0), preco (>0).
//adicionarEstoque/retirarEstoque validam qnt > 0 e saldo suficiente.
public class Produto {
	private int codigo;
	private int qntDisponivel;
	private double preco;

	public Produto(int codigo, int qntDisponivel, double preco)
			throws MenorIgual0Exception, QuantidadeNegativaException {
		setCodigo(codigo);
		setQntDisponivel(qntDisponivel);
		setPreco(preco);
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) throws MenorIgual0Exception {
		if (codigo <= 0) {
			throw new MenorIgual0Exception("Código");
		}

		this.codigo = codigo;
	}

	public int getQntDisponivel() {
		return qntDisponivel;
	}

	public void setQntDisponivel(int qntDisponivel) throws QuantidadeNegativaException {
		if (qntDisponivel < 0) {
			throw new QuantidadeNegativaException("Quantidade disponível");
		}

		this.qntDisponivel = qntDisponivel;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) throws MenorIgual0Exception {
		if (preco <= 0) {
			throw new MenorIgual0Exception("Preço");
		}

		this.preco = preco;
	}

	public String imprimirDados() {
		return "Código: " + getCodigo() + " - Quantidade disponível: " + getQntDisponivel() + " - Preço: " + getPreco();
	}

	public void adicionarEstoque(int qnt) throws MenorIgual0Exception {
		if (qnt <= 0) {
			throw new MenorIgual0Exception("Quantidade");
		}

		this.qntDisponivel += qnt;
	}

	public void retirarEstoque(int qnt) throws MenorIgual0Exception, SaldoInsuficienteException {
		if (qnt <= 0) {
			throw new MenorIgual0Exception("Quantidade");
		}
		if (getQntDisponivel() < qnt) {
			throw new SaldoInsuficienteException();
		}

		this.qntDisponivel -= qnt;
	}
}
