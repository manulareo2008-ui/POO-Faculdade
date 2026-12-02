package Questao9;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

/*
 * QUESTÃO 9 — Inventário recursivo com exportação em CSV
 *
 * ENUNCIADO (resumo): pedir uma pasta-raiz e percorrer TODA a estrutura (subpastas em qualquer nível). Gerar
 * inventario.csv FORA da pasta analisada com: caminho relativo à raiz; extensão; tamanho em bytes de cada arquivo.
 * Exibir: qtd de arquivos, qtd de subpastas, tamanho total, caminho do maior arquivo. A raiz NÃO conta como subpasta.
 * Se uma subpasta não puder ser listada, informar o caminho e continuar com as demais.
 *
 * COMO O CÓDIGO FUNCIONA:
 *  - gerar(raiz, saida): abre o PrintWriter (try-with-resources fecha sozinho), escreve o cabeçalho e chama percorrer(raiz, "").
 *  - percorrer(pasta, relativo) é RECURSIVO: para cada item de listFiles():
 *        pasta  -> pastas++ e chama percorrer(item, caminho + "/")   (o método chama a si mesmo, descendo um nível)
 *        arquivo-> conta, soma o tamanho, atualiza o maior e escreve uma linha no CSV.
 *  - listFiles() == null -> registra o caminho em 'falhas' e RETORNA (não derruba o programa; as outras pastas continuam).
 *  - O contador de subpastas só soma dentro do for => a raiz nunca é contada (exigência do enunciado).
 *  - O CSV fica em atributo da classe para a recursão poder escrever nele sem passar como parâmetro.
 *
 * ARMADILHAS: se o CSV for gravado DENTRO da pasta analisada ele aparece no próprio inventário (por isso o main pede
 *   um caminho de saída separado); nome de arquivo com ';' quebraria o CSV; arquivo oculto ".algo" -> extensão vazia.
 * PARA ADAPTAR: "profundidade máxima" -> parâmetro int nivel no percorrer e pare quando passar do limite;
 *   "só .pdf" -> if (extensao.equals("pdf")) antes de escrever a linha.
 */
public class Inventario {
	private int arquivos;
	private int pastas;
	private long total;
	private File maior;
	private String falhas = "";
	private PrintWriter csv;

	// a saída deve ficar FORA da pasta analisada, senão entra no próprio inventário
	public void gerar(File raiz, File saida) throws FileNotFoundException {
		try (PrintWriter pw = new PrintWriter(saida)) {
			csv = pw;
			pw.println("caminho;extensao;tamanho");
			percorrer(raiz, "");
		}
		System.out.println("Arquivos: " + arquivos + " | Subpastas: " + pastas + " | Total: " + total + " bytes");
		if (maior != null) {
			System.out.println("Maior: " + maior.getPath());
		}
		if (!falhas.isEmpty()) {
			System.out.println("Não listadas:\n" + falhas);
		}
	}

	private void percorrer(File pasta, String relativo) {
		File[] itens = pasta.listFiles();
		if (itens == null) { // não conseguiu listar: registra e continua
			falhas += pasta.getPath() + "\n";
			return;
		}
		for (File item : itens) {
			String caminho = relativo + item.getName();
			if (item.isDirectory()) {
				pastas++;
				percorrer(item, caminho + "/"); // recursão: o método chama a si mesmo
			} else {
				arquivos++;
				total += item.length();
				if (maior == null || item.length() > maior.length()) {
					maior = item;
				}
				String nome = item.getName();
				int ponto = nome.lastIndexOf('.');
				String extensao = ponto <= 0 ? "" : nome.substring(ponto + 1);
				csv.println(caminho + ";" + extensao + ";" + item.length());
			}
		}
	}

	public static void main(String[] args) throws FileNotFoundException {
		Scanner leitor = new Scanner(System.in);
		System.out.print("Pasta-raiz: ");
		File raiz = new File(leitor.nextLine());
		System.out.print("Arquivo CSV de saída (FORA da pasta-raiz): ");
		File saida = new File(leitor.nextLine());
		if (!raiz.isDirectory()) {
			System.out.println("Pasta-raiz inválida");
		} else {
			new Inventario().gerar(raiz, saida);
		}
		leitor.close();
	}
}
