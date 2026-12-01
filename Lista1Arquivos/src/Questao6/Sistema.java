package Questao6;

import java.io.File;
import java.io.IOException;

public class Sistema {
	
	public static void main(String[] args) {
		new Sistema();
	}
	
	public Sistema() {
		new File("medicoes.dat").delete();
		try {
			Medicao m1 = new Medicao(1, 35, true);
			Medicao m2 = new Medicao(2, 40, true);
			Medicao m3 = new Medicao(3, 20, false);
			
			ListaMedicoes lista = new ListaMedicoes();
			lista.cadastrar(m1);
			lista.cadastrar(m2);
			lista.cadastrar(m3);
			
			System.out.println(lista.listar());
			System.out.println("Média das validadas: " + lista.mediaValidadas());
			
		} catch(IOException | MenorIgual0Exception | NenhumaMedicaoValidadaException e) {
			System.out.println(e.getMessage());
		}
		
		try {
			Medicao m1 = new Medicao(-1, 25, true);
			System.out.println("FALHA: aceitou código -1");
			
			
		} catch(MenorIgual0Exception e) {
			System.out.println(e.getMessage());
		}
		
		try {
			new File("medicoes.dat").delete();
			Medicao m1 = new Medicao(1, 35, false);
			Medicao m2 = new Medicao(2, 40, false);
			Medicao m3 = new Medicao(3, 20, false);
			
			ListaMedicoes lista = new ListaMedicoes();
			lista.cadastrar(m1);
			lista.cadastrar(m2);
			lista.cadastrar(m3);
			
			lista.mediaValidadas();
			System.out.println("FALHA: devia lançar");
		} catch(IOException | MenorIgual0Exception | NenhumaMedicaoValidadaException e) {
			System.out.println(e.getMessage());
		}
	}
}
