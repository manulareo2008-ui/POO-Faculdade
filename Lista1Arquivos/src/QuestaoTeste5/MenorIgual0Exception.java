package QuestaoTeste5;

public class MenorIgual0Exception extends Exception {
	public MenorIgual0Exception(String campo) {
		super(campo + " deve maior que 0");
	}
}
