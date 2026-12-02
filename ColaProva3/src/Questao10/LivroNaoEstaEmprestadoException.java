package Questao10;

public class LivroNaoEstaEmprestadoException extends Exception{
	public LivroNaoEstaEmprestadoException() {
		super("Livro não está emprestado");
	}
}
