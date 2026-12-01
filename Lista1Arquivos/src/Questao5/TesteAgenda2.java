package Questao5;

public class TesteAgenda2 {
	public static void main(String[] args) throws Exception {
		Agenda ag = new Agenda();
		System.out.println(ag.listar());

		try {
			ag.cadastrar(new Contato(1, "Outra", "000"));
		} catch (IllegalArgumentException e) {
			System.out.println("recusou: " + e.getMessage());
		}
	}
}