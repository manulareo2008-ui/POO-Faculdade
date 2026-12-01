package Questao7;

public class QuantidadeNegativaException extends Exception{
	public QuantidadeNegativaException(String campo) {
		super(campo + " não pode ser negativo(a)");
	}
}
