package Questao2;

import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

/*
 * QUESTÃO 2 — Criar a estrutura de um projeto
 *
 * ENUNCIADO (resumo): pedir a pasta-base e o nome do projeto. Criar, dentro da pasta-base, a pasta do projeto com as
 * subpastas dados, relatorios e backup e o arquivo VAZIO README.txt. Informar o que foi criado e o que já existia.
 * Se parte da estrutura já existe, completar o que falta e preservar o que existe. Se um ARQUIVO ocupar o caminho de
 * uma pasta, informar o conflito.
 *
 * COMO O CÓDIGO FUNCIONA — um molde único, repetido para o projeto, para cada subpasta e para o README:
 *      não existe                 -> tenta criar (mkdir). Deu certo = "criado"; false = "falha".
 *      existe e é do tipo certo   -> "já existia" (não mexe).
 *      existe e é do tipo errado  -> "conflito" (ex.: um arquivo chamado "backup" no lugar da pasta).
 *  - Primeiro valida a pasta-base: if (!pasta.isDirectory()) -> avisa e return (não cria caminhos inventados).
 *  - As subpastas ficam dentro de if (novoProjeto.isDirectory()), e NÃO dentro do "criou o projeto": assim o programa
 *    completa uma estrutura que já existia pela metade (2ª execução, ou depois de apagar uma subpasta).
 *  - README vazio: new PrintWriter(readme).close(). O construtor do PrintWriter cria o arquivo; o close() o fecha vazio.
 *    Dá FileNotFoundException se a pasta não existir -> vai para o catch e conta como "falha".
 *  - Cada resultado é acumulado em uma String (criado / jaExistia / conflito / falha) e impresso só no final.
 *
 * NA COLA o molde está em garantirPasta(File) e garantirArquivoVazio(File); criar(pastaBase, projeto) chama os dois.
 *
 * ARMADILHAS: mkdir() cria só o último nível e devolve false (sem exceção) se não conseguir; mkdirs() cria a cadeia
 *   inteira e devolve false também quando a pasta JÁ existe (por isso não serve para decidir "já existia");
 *   o nome do item no relatório deve ser igual ao nome real da pasta; faltar o ramo do "não" deixa casos mudos.
 * TESTE (3 execuções): 1ª cria tudo; 2ª diz que tudo já existia; apague "dados" e rode: recria só ele.
 */
public class Questao2 {
	private String criados = "";
	private String jaExistiam = "";
	private String conflitos = "";
	private String falhas = "";

	public void criar(File pastaBase, String projeto) {
		if (!pastaBase.isDirectory()) {
			System.out.println("A pasta-base não existe ou não é uma pasta");
			return;
		}
		File pasta = new File(pastaBase, projeto);
		garantirPasta(pasta);

		if (pasta.isDirectory()) { // só continua se a pasta do projeto está utilizável
			garantirPasta(new File(pasta, "dados"));
			garantirPasta(new File(pasta, "relatorios"));
			garantirPasta(new File(pasta, "backup"));
			garantirArquivoVazio(new File(pasta, "README.txt"));
		}
		System.out.println("Criados:\n" + criados);
		System.out.println("Já existiam:\n" + jaExistiam);
		System.out.println("Conflitos:\n" + conflitos);
		System.out.println("Falhas:\n" + falhas);
	}

	private void garantirPasta(File p) {
		if (!p.exists()) {
			if (p.mkdir()) {
				criados += p.getName() + "\n";
			} else {
				falhas += p.getName() + "\n";
			}
		} else if (p.isDirectory()) {
			jaExistiam += p.getName() + "\n";
		} else {
			conflitos += p.getName() + " (é um arquivo)\n";
		}
	}

	private void garantirArquivoVazio(File a) {
		if (!a.exists()) {
			try {
				PrintWriter pw = new PrintWriter(a); // cria o arquivo
				pw.close(); // fechou sem escrever: fica com 0 bytes
				criados += a.getName() + "\n";
			} catch (FileNotFoundException e) {
				falhas += a.getName() + "\n";
			}
		} else if (a.isFile()) {
			jaExistiam += a.getName() + "\n"; // NÃO recriar: apagaria o conteúdo
		} else {
			conflitos += a.getName() + " (é uma pasta)\n";
		}
	}

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		System.out.print("Caminho da pasta: ");
		File pasta = new File(leitor.nextLine());
		System.out.print("Nome do projeto: ");
		String projeto = leitor.nextLine();
		new Questao2().criar(pasta, projeto);
		leitor.close();
	}
}
