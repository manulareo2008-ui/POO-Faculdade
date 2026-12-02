package Questao10;

import java.io.Serializable;
//EMPRESTIMO: código, Livro, dataEmprestimo e dataDevolucao (String). 
//Serializable (o Livro dentro dele também precisa ser).
public class Emprestimo implements Serializable {
	private static final long serialVersionUID = 1L;
	private int codigo;
	private Livro livro;
	private String dataEmprestimo;
	private String dataDevolucao;

	public Emprestimo(int codigo, Livro livro, String dataEmprestimo) throws MenorIgual0Exception, CampoVazioException {
		setCodigo(codigo);
		setLivro(livro);
		setDataEmprestimo(dataEmprestimo);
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

	public Livro getLivro() {
		return livro;
	}

	public void setLivro(Livro livro) throws CampoVazioException {
		if (livro == null) {
			throw new CampoVazioException("Livro");
		}

		this.livro = livro;
	}

	public String getDataEmprestimo() {
		return dataEmprestimo;
	}

	public void setDataEmprestimo(String dataEmprestimo) throws CampoVazioException {
		if (dataEmprestimo == null || dataEmprestimo.isBlank()) {
			throw new CampoVazioException("Data de emprestimo");
		}

		this.dataEmprestimo = dataEmprestimo;
	}

	public String getDataDevolucao() {
		return dataDevolucao;
	}

	public void setDataDevolucao(String dataDevolucao) {
		this.dataDevolucao = dataDevolucao;
	}

	public void devolver(String data) throws CampoVazioException, LivroNaoEstaEmprestadoException {
		if (data == null || data.isBlank()) {
			throw new CampoVazioException("Data");
		}
		livro.devolver();
		this.dataDevolucao = data;
	}
}