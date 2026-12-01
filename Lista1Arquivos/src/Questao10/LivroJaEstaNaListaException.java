package Questao10;

public class LivroJaEstaNaListaException extends Exception{
	public LivroJaEstaNaListaException() {
		super("Livro já está na lista");
	}
}
