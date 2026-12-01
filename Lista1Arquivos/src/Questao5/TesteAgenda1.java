package Questao5;

import java.io.FileNotFoundException;

public class TesteAgenda1 {
	public static void main(String[] args) throws CampoVazioException, MenorIgual0Exception, FileNotFoundException {
		Agenda ag = new Agenda();
		
		ag.cadastrar(new Contato(1, "Ana", "111"));
		ag.cadastrar(new Contato(2, "Bia", "222"));
		ag.cadastrar(new Contato(3, "Caio", "333"));
		
		System.out.println("alterar(1, null, 999): " + ag.alterar(1, null, "999"));
		System.out.println("alterar(1, Ana Maria, null): " + ag.alterar(1, "Ana Maria", null));
		System.out.println("alterar(9, X, null): " + ag.alterar(9, "X", null));
		System.out.println("excluir(2): " + ag.excluir(2));
		System.out.println("excluir(9): " + ag.excluir(9));
	}
}
