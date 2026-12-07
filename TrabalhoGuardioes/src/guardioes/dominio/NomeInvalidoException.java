package guardioes.dominio;

/**
 * Exceção lançada quando o nome do jogador não respeita as regras:
 * de 1 a 20 caracteres (sem contar espaços nas pontas) e sem ponto e vírgula,
 * porque o ponto e vírgula é o separador usado no arquivo do ranking.
 */
public class NomeInvalidoException extends Exception {

	private static final long serialVersionUID = 1L;

	/** Cria a exceção com a mensagem fixa que explica a regra do nome. */
	public NomeInvalidoException() {
		super("Nome inválido: informe de 1 a 20 caracteres, sem ponto e vírgula (;).");
	}
}
