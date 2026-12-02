package Questao1;

import java.io.File;
import java.util.Scanner;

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
public class Questao1 {

	public static void main(String[] args) {
		new Questao1();
	}

	public Questao1() {
		Scanner leitor = new Scanner(System.in);
		System.out.print("Caminho: ");
		File f = new File(leitor.nextLine());

		if (!f.exists()) {
			System.out.println("Caminho inexistente");
		} else {
			System.out.println(f.isFile() ? "Arquivo" : "Diretório");
			System.out.println("Nome: " + f.getName());
			System.out.println("Caminho absoluto: " + f.getAbsolutePath());
			System.out.println("Pode ler: " + f.canRead());
			System.out.println("Pode escrever: " + f.canWrite());
			if (f.isFile()) {
				System.out.println("Tamanho: " + f.length() + " bytes");
			}
		}
		leitor.close();
	}
}
