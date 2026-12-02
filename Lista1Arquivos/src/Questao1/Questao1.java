/*
 * QUESTÃO 1 — Inspeção de um caminho
 *
 * ENUNCIADO (resumo): ler um caminho; dizer se existe. Se existir: é arquivo ou diretório; mostrar nome,
 * caminho absoluto e permissões de leitura e escrita. Se for arquivo, mostrar também o tamanho em bytes.
 *
 * COMO O CÓDIGO FUNCIONA:
 *  - new File(caminho) NÃO cria nada no disco: só cria um objeto que representa o caminho.
 *  - Quem responde de verdade é o sistema de arquivos, quando chamamos os métodos:
 *      exists() -> isFile() (senão é diretório) -> getName() / getAbsolutePath() -> canWrite() / canRead() -> length().
 *  - length() só faz sentido para ARQUIVO (por isso fica dentro de if (f.isFile())).
 *  - canRead()/canWrite() devolvem boolean: imprimir o boolean OU usar if/else ("Pode ler" / "Não pode ler").
 *
 * ARMADILHAS: esquecer o ramo do "não existe"; confundir getName() (só o nome) com getAbsolutePath() (caminho inteiro);
 *   chamar length() em pasta.
 * PARA ADAPTAR: "data da última modificação" -> f.lastModified() (long, em milissegundos; use new Date(...) para exibir);
 *   "é oculto?" -> f.isHidden().
 */

package Questao1;

import java.io.File;
import java.util.Scanner;

public class Questao1 {
	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		System.out.print("Qual o caminho: ");
		File arquivo = new File(leitor.nextLine());
		
		if(arquivo.exists()) {
			System.out.println("Existe");
			if(arquivo.isFile()) {
				System.out.println("É um arquivo");
			} else {
				System.out.println("É uma pasta");
			}
			
			System.out.println("Nome: " + arquivo.getName());
			System.out.println("Caminho absoluto: " + arquivo.getAbsolutePath());
			if(arquivo.canRead()) {
				System.out.println("Pode ler");
			} else {
				System.out.println("Não pode ler");
			}
			if(arquivo.canWrite()) {
				System.out.println("Pode escrever");
			} else {
				System.out.println("Não pode escrever");
			}
			
			if(arquivo.isFile()) {
				System.out.println("O arquivo tem " + arquivo.length() + " bytes");
			}
			
		} else {
			System.out.println("Não existe");
		}
		
		leitor.close();
	}
}