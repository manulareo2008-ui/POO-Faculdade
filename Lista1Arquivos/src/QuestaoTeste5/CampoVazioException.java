package QuestaoTeste5;

public class CampoVazioException extends Exception {
	public CampoVazioException(String campo) {
		super(campo + " deve ser preenchido");
	}
}
