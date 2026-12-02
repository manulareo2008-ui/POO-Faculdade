package Questao3;

import java.io.File;
import java.util.Scanner;

/*
 * QUESTÃO 3 — Resumo do conteúdo de um diretório
 *
 * ENUNCIADO (resumo): ler o caminho de um diretório e listar o que está DIRETAMENTE nele: nome e tipo de cada item,
 * e o tamanho em bytes dos arquivos. No fim: quantidade de arquivos, quantidade de subpastas, soma dos tamanhos dos
 * arquivos e nome do maior arquivo (quando houver). Tratar: diretório vazio, caminho inválido, falha na listagem.
 *
 * COMO O CÓDIGO FUNCIONA:
 *  - Valida em camadas: exists() -> isDirectory() -> listFiles().
 *  - listFiles() devolve File[] com os itens do primeiro nível. Devolve NULL se não conseguiu listar (sem permissão, etc.)
 *    e um array de length 0 se a pasta está vazia: são dois casos diferentes e os dois precisam de mensagem.
 *  - For-each sobre o array: se isDirectory() -> conta subpasta; senão -> conta arquivo, soma length() e atualiza o maior.
 *  - "Maior arquivo": variável File maior = null; atualiza com (maior == null || item.length() > maior.length()).
 *    O "maior == null" vem PRIMEIRO para não dar NullPointerException no primeiro arquivo.
 *    Se terminar null = não há arquivos (pasta só com subpastas) -> mensagem específica.
 *  - A soma usa long (tamanho de arquivo pode passar do limite do int).
 *
 * ARMADILHAS: confundir null com vazio; length() de pasta não é tamanho do conteúdo; não conta recursivamente
 *   (isso é a Questão 9); esquecer os ramos "não existe" e "não é pasta".
 * PARA ADAPTAR: "só arquivos .txt" -> if (item.getName().endsWith(".txt")); "menor arquivo" -> inverta o > para <.
 */
public class Questao3 {

	public void listar(File pasta) {
		if (!pasta.exists()) {
			System.out.println("Caminho inválido");
			return;
		}
		if (!pasta.isDirectory()) {
			System.out.println("Não é um diretório");
			return;
		}
		File[] itens = pasta.listFiles(); // null se não conseguir listar
		if (itens == null) {
			System.out.println("Falha na listagem");
			return;
		}
		if (itens.length == 0) {
			System.out.println("Diretório vazio");
			return;
		}

		int arquivos = 0;
		int subpastas = 0;
		long soma = 0;
		File maior = null;
		for (File item : itens) {
			if (item.isDirectory()) {
				System.out.println("[pasta]   " + item.getName());
				subpastas++;
			} else {
				System.out.println("[arquivo] " + item.getName() + " - " + item.length() + " bytes");
				arquivos++;
				soma += item.length();
				if (maior == null || item.length() > maior.length()) {
					maior = item;
				}
			}
		}
		System.out.println("Arquivos: " + arquivos + " | Subpastas: " + subpastas + " | Soma: " + soma + " bytes");
		if (maior != null) {
			System.out.println("Maior arquivo: " + maior.getName());
		}
	}

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		System.out.print("Caminho do diretório: ");
		new Questao3().listar(new File(leitor.nextLine()));
		leitor.close();
	}
}
