package Questao4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
 * QUESTÃO 4 — Ler notas.txt (nome;nota) e gerar relatorio.txt
 *
 * ENUNCIADO (resumo): ler notas.txt (um estudante por linha: nome;nota, nota de 0 a 10 com PONTO decimal) e gerar
 * relatorio.txt com nome, nota e situação (aprovado se nota >= 6,0). Linha inválida: informar o NÚMERO da linha e seguir
 * com as demais. No fim do relatório: quantidade de aprovados, de reprovados e a média das notas válidas.
 * Sem nenhum registro válido: informar que a média está indisponível.
 *
 * COMO O CÓDIGO FUNCIONA:
 *  - Scanner(new File("notas.txt")) lê linha por linha (while hasNextLine); PrintWriter(relatorio) escreve com println.
 *  - Contador 'linha' é incrementado a cada leitura: é ele que informa "Linha N ruim".
 *  - texto.split(";") separa nome e nota. partes[1] pode não existir (linha sem ";") -> ArrayIndexOutOfBoundsException.
 *  - Double.parseDouble(partes[1]) lança NumberFormatException se não for número (ex.: "abc" ou "7,5" com vírgula).
 *    NumberFormatException É UM IllegalArgumentException, por isso o catch (ArrayIndexOutOfBoundsException |
 *    IllegalArgumentException e) pega os dois e ainda pega os "throw new IllegalArgumentException" que nós mesmos lançamos
 *    (nome em branco; nota fora de 0..10).
 *  - A validação da nota usa !(nota >= 0 && nota <= 10): também rejeita NaN (parseDouble("NaN") é aceito pelo Java!).
 *  - Só depois de TUDO validado é que se atualiza aprovados/reprovados/média/validos e se escreve a linha: linha inválida
 *    não suja o relatório nem as contas (por isso o try envolve o bloco inteiro).
 *  - Média = soma / validos; se validos == 0 não se divide (evita NaN) e escreve "média indisponível".
 *  - saida.close() obrigatório: sem ele o PrintWriter pode deixar o arquivo vazio (o texto fica no buffer).
 *
 * ARMADILHAS: contar a linha só quando válida (o número deve ser da linha do arquivo, inclusive das inválidas);
 *   usar nextInt/nextDouble misturado com nextLine; esquecer o close(); dividir por zero na média.
 * PARA ADAPTAR: separador "," -> split(","); nota mínima 7 -> mude o >= 6.0; "mostrar a maior nota" -> variável double maior.
 */
public class Questao4 {

	public static void main(String[] args) {
		new Questao4();
	}

	public Questao4() {
		// try com recursos: fecha o Scanner e o PrintWriter sozinho, mesmo com erro
		try (Scanner leitor = new Scanner(new File("notas.txt")); PrintWriter saida = new PrintWriter(new File("relatorio.txt"))) {
			int linha = 0;
			int aprovados = 0;
			int reprovados = 0;
			int validos = 0;
			double soma = 0;

			while (leitor.hasNextLine()) {
				linha++;
				String[] partes = leitor.nextLine().split(";"); // nome;nota
				try {
					double nota = Double.parseDouble(partes[1]); // NumberFormatException se não for número
					if (partes[0].isBlank()) {
						throw new IllegalArgumentException("Nome vazio");
					}
					if (nota < 0 || nota > 10) {
						throw new IllegalArgumentException("Nota fora de 0 a 10");
					}
					String situacao;
					if (nota >= 6.0) {
						situacao = "APROVADO";
						aprovados++;
					} else {
						situacao = "REPROVADO";
						reprovados++;
					}
					soma += nota;
					validos++;
					saida.println(partes[0] + ";" + nota + ";" + situacao);
				} catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e) {
					// NumberFormatException é subclasse de IllegalArgumentException
					System.out.println("Linha " + linha + " inválida");
				}
			}
			saida.println("Aprovados: " + aprovados + " | Reprovados: " + reprovados);
			if (validos == 0) {
				saida.println("Média indisponível");
			} else {
				saida.println("Média: " + soma / validos);
			}
		} catch (FileNotFoundException e) {
			System.out.println("Arquivo não encontrado: " + e.getMessage());
		}
	}
}
