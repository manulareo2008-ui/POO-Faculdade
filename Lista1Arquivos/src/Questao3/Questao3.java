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

package Questao3;

import java.io.File;
import java.util.Scanner;

public class Questao3 {

	public static void main(String[] args) {
		new Questao3();
	}

	public Questao3() {
		Scanner leitor = new Scanner(System.in);

		System.out.print("Qual o caminho do diretório: ");
		String caminho = leitor.nextLine();

		File pastaBase = new File(caminho);
		if (pastaBase.exists()) {
			if (pastaBase.isDirectory()) {

				int qntArquivos = 0;
				int qntSubpastas = 0;
				long somaTamanhoArquivos = 0;
				File maior = null;

				File[] arquivosDaPastaBase = pastaBase.listFiles();
				if (arquivosDaPastaBase == null) {
					System.out.println("Falha na listagem");
				} else if (arquivosDaPastaBase.length == 0) {
					System.out.println("Pasta-base sem nada dentro");
				} else {
					for (File itens : arquivosDaPastaBase) {
						System.out.println("Nome: " + itens.getName());
						if (itens.isDirectory()) {
							System.out.println(itens.getName() + " é um Diretório");
							qntSubpastas++;
						} else {
							System.out.println(itens.getName() + " é um Arquivo");
							System.out.println(itens.getName() + " possui " + itens.length() + " bytes\n");
							qntArquivos++;
							somaTamanhoArquivos += itens.length();

							if (maior == null || itens.length() > maior.length()) {
								maior = itens;
							}
						}
					}
					
					System.out.println("Quantidade de arquivos dentro da pasta-base: " + qntArquivos);
					System.out.println("Quantidade de subpastas dentro da pasta-base: " + qntSubpastas);
					System.out.println("Soma dos tamanhos dos arquivos da pasta-base: " + somaTamanhoArquivos);
					if (maior == null) {
						System.out.println("Não há arquivos dentro da pasta-base");
					} else {
						System.out.println("Maior arquivo da pasta-base: " + maior.getName());
					}
				}
				
			} else {
				System.out.println("A pasta-base não é uma pasta");
			}

		} else {
			System.out.println("A pasta-base não existe");
		}
	}
}
