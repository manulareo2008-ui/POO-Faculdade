package Questao10;

public class MenorIgual0Exception extends Exception{
	public MenorIgual0Exception(String campo) {
		super(campo + " deve ser maior que 0");
	}
}
