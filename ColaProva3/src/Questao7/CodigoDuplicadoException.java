package Questao7;

public class CodigoDuplicadoException extends Exception{
	public CodigoDuplicadoException() {
		super("Código já cadastrado");
	}
}
