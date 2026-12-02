package Questao10;

import java.io.Serializable;
//LIVRO: código, autor, título, emprestado (boolean).
//emprestar()/devolver() lançam exceção se já está (ou não está) emprestado. Serializable.
public class Livro implements Serializable {
	private static final long serialVersionUID = 1L;
	private int codigo;
	private String autor;
	private boolean emprestado;
	private String titulo;
	
	public Livro(int codigo, String autor, String titulo) throws MenorIgual0Exception, CampoVazioException {
		setCodigo(codigo);
		setTitulo(titulo);
		setAutor(autor);
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) throws MenorIgual0Exception {
		if(codigo <= 0 ) {
			throw new MenorIgual0Exception("Código");
		}
		
		this.codigo = codigo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) throws CampoVazioException {
		if(autor == null || autor.isBlank()) {
			throw new CampoVazioException("Autor");
		}
		
		this.autor = autor;
	}

	public boolean isEmprestado() {
		return emprestado;
	}

	public void setEmprestado(boolean emprestado) {
		this.emprestado = emprestado;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) throws CampoVazioException {
		if(titulo == null || titulo.isBlank()) {
			throw new CampoVazioException("Título");
		}
		this.titulo = titulo;
	}
	
	public void emprestar() throws LivroJaEmprestadoException {
		if(emprestado) {
			throw new LivroJaEmprestadoException();
		}
		emprestado = true;
	}
	
	public void devolver() throws LivroNaoEstaEmprestadoException {
		if(!emprestado) {
			throw new LivroNaoEstaEmprestadoException();
		}
		emprestado = false;
	}
}
