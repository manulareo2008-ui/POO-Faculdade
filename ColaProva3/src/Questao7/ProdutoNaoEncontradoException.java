package Questao7;

public class ProdutoNaoEncontradoException extends Exception{
	public ProdutoNaoEncontradoException() {
		super("Produto não encontrado");
	}
}
