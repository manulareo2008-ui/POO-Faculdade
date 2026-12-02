package Questao10;

public class LivroJaEmprestadoException extends Exception{
	public LivroJaEmprestadoException() {
		super("Livro já emprestado");
	}
}
