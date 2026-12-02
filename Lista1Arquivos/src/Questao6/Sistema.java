/*
 * QUESTÃO 6 — Medições de temperatura em arquivo BINÁRIO (medicoes.dat)

 *
 * ENUNCIADO (resumo): gravar medições em medicoes.dat; cada registro tem, NESTA ORDEM: código do sensor (int),
 * temperatura (double), validada (boolean). Permitir ACRESCENTAR medições preservando as existentes, listar todas e,
 * no fim da listagem, mostrar a média das temperaturas das medições VALIDADAS; mensagem específica se nenhuma foi validada.
 *
 * ESTRUTURA: Medicao (dado + validação) / ListaMedicoes (arquivo + regras) / Sistema (teste com 3 cenários).
 *
 * COMO O ARQUIVO É TRATADO:
 *  - Registro de tamanho fixo: writeInt (4) + writeDouble (8) + writeBoolean (1) = 13 bytes por medição.
 *  - Gravar: new FileOutputStream(arquivo, true) -> new DataOutputStream(fos) -> writeInt, writeDouble, writeBoolean.
 *    O "true" acrescenta ao final (sem ele cada cadastro apagaria as medições anteriores).
 *    try-with-resources fecha o stream mais externo (o Data...Stream) sozinho.
 *  - Ler (carregar, no construtor): se !exists() -> return. Depois while (true) { readInt; readDouble; readBoolean; add }.
 *    Não existe sentinela como -1 (qualquer valor pode ser dado real): o fim é sinalizado pela EOFException lançada pelo
 *    readXxx(). Ela interrompe o while(true) e cai no catch (EOFException e) { } VAZIO (é o fim normal, não um erro).
 *  - A ORDEM de leitura tem que ser idêntica à de escrita; senão os bytes são interpretados no tipo errado (lixo).
 *  - mediaValidadas(): percorre a lista, soma só as validadas e conta; se validados == 0 lança
 *    NenhumaMedicaoValidadaException (mensagem fixa) em vez de dividir por zero.
 *  - Sistema.main só faz new Sistema(); o Sistema apaga medicoes.dat no início para o teste ser repetível.
 *
 * ARMADILHAS: write(int) grava 1 byte (use writeInt); esquecer o catch de EOFException; ler em outra ordem; esquecer o "true".
 * PARA ADAPTAR: novo campo String -> writeUTF/readUTF (2 + n bytes, o registro deixa de ter tamanho fixo);
 *   média de todas -> tire o if (m.isValidada()).
 */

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
