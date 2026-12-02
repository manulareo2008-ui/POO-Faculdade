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
 * ARMADILHAS: mkdir() cria só o último nível e devolve false (sem exceção) se não conseguir; mkdirs() cria a cadeia
 *   inteira e devolve false também quando a pasta JÁ existe (por isso não serve para decidir "já existia");
 *   o nome do item no relatório deve ser igual ao nome real da pasta; faltar o ramo do "não" deixa casos mudos.
 * TESTE (3 execuções): 1ª cria tudo; 2ª diz que tudo já existia; apague "dados" e rode: recria só ele.
 */

package Questao2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Questao2 {
	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		System.out.print("Caminho da pasta: ");
		File pasta = new File(leitor.nextLine());
		System.out.print("Nome do projeto: ");
		String projeto = leitor.nextLine();

		String criado = "Criado(a): \n";
		String jaExistia = "Já existia: \n";
		String conflito = "Gerou conflito na hora de criar: \n";
		String falha = "Gerou falha na hora de criar: \n";

		if (!pasta.isDirectory()) {
			System.out.println("Pasta-base inválida");
			return;
		}

		File novoProjeto = new File(pasta, projeto);

		if (!novoProjeto.exists()) {
			if (novoProjeto.mkdir()) {
				criado += projeto + "\n";
			} else {
				falha += projeto + "\n";
			} 
		} else if(novoProjeto.isDirectory()) {
			jaExistia += projeto + "\n";
		} else {
			conflito += projeto + "\n";
		}

		if (novoProjeto.isDirectory()) {
			File subpastaDados = new File(novoProjeto, "dados");
			if (!subpastaDados.exists()) {
				if (subpastaDados.mkdir()) {
					criado += "dados \n";
				} else {
					falha += "dados \n";
				}
			} else if (subpastaDados.isDirectory()) {
				jaExistia += "dados \n";
			} else {
				conflito += "dados \n";
			}
		}

		if (novoProjeto.isDirectory()) {
			File subpastaRelatorio = new File(novoProjeto, "relatorios");
			if (!subpastaRelatorio.exists()) {
				if (subpastaRelatorio.mkdir()) {
					criado += "relatorio \n";
				} else {
					falha += "relatorio \n";
				}
			} else if (subpastaRelatorio.isDirectory()) {
				jaExistia += "relatorio \n";
			} else {
				conflito += "relatorio \n";
			}
		}

		if (novoProjeto.isDirectory()) {
			File subpastaBackup = new File(novoProjeto, "backup");
			if (!subpastaBackup.exists()) {
				if (subpastaBackup.mkdir()) {
					criado += "backup \n";
				} else {
					falha += "backup \n";
				}
			} else if (subpastaBackup.isDirectory()) {
				jaExistia += "backup \n";
			} else {
				conflito += "backup \n";
			}
		}

		if (novoProjeto.isDirectory()) {
			File readme = new File(novoProjeto, "README.txt");
			if (!readme.exists()) {
				try {
					PrintWriter pw = new PrintWriter(readme);
					pw.close();
					criado += "README.txt \n";
				} catch (FileNotFoundException e) {
					falha += "README.txt \n";
				}
			} else if (readme.isFile()) {
				jaExistia += "README.txt \n";
			} else {
				conflito += "README.txt \n";
			}
		}

		System.out.println(criado);
		System.out.println(jaExistia);
		System.out.println(falha);
		System.out.println(conflito);

		leitor.close();
	}
}