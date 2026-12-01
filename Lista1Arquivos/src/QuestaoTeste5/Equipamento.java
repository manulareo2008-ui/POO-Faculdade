package QuestaoTeste5;

public class Equipamento {
	private int codigo;
	private String patrimonio;
	private String descricao;
	private double valor;

	public Equipamento(int codigo, String patrimonio, String descricao, double valor)
			throws CampoVazioException, MenorIgual0Exception {
		setCodigo(codigo);
		setPatrimonio(patrimonio);
		setDescricao(descricao);
		setValor(valor);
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

	public String getPatrimonio() {
		return patrimonio;
	}

	public void setPatrimonio(String patrimonio) throws CampoVazioException {
		if (patrimonio == null || patrimonio.isBlank()) {
			throw new CampoVazioException("Patrimônio");
		}
		if (patrimonio.contains(";")) {
			throw new IllegalArgumentException("Patrimônio não pode conter ;");
		}

		this.patrimonio = patrimonio;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) throws CampoVazioException {
		if (descricao == null || descricao.isBlank()) {
			throw new CampoVazioException("Descrição");
		}
		if (descricao.contains(";")) {
			throw new IllegalArgumentException("Descrição não pode conter ;");
		}

		this.descricao = descricao;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) throws MenorIgual0Exception {
		if (valor <= 0) {
			throw new MenorIgual0Exception("Valor");
		}

		this.valor = valor;
	}

	public String imprimirDados() {
		return "Código: " + getCodigo() + " - Patrimônio: " + getPatrimonio() + " - Descrição: " + getDescricao()
				+ " - Valor: " + getValor();
	}

	public String umaLinha() {
		return getCodigo() + ";" + getPatrimonio() + ";" + getDescricao() + ";" + getValor();
	}
}
