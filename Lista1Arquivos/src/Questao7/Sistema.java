/*
 * QUESTÃO 7 — Controle de estoque em arquivo BINÁRIO (estoque.dat)
 *
 * ENUNCIADO (resumo): para cada produto guardar, NESTA ORDEM: código (int), quantidade disponível (int) e preço
 * unitário (double). Menu: cadastrar, listar, registrar entrada, registrar saída. Impedir código duplicado e saída
 * maior que o saldo. Ao registrar movimentação, localizar o produto pelo código e atualizar a quantidade no arquivo,
 * preservando o tamanho e os demais dados.
 *
 * ESTRUTURA: Produto (dado + regras de estoque) / ListaProdutos (arquivo + Map<Integer, Produto>) / Sistema (menu).
 *
 * COMO O ARQUIVO É TRATADO:
 *  - Registro fixo: writeInt (4) + writeInt (4) + writeDouble (8) = 16 bytes por produto.
 *  - cadastrar: valida (null; containsKey -> CodigoDuplicadoException) ANTES de gravar; grava em APPEND (true) e só então
 *    coloca no Map. Se a gravação falhar, o Map não fica com um produto que não está no arquivo.
 *  - carregar (construtor): !exists -> return; while (true) { readInt, readInt, readDouble; new Produto; put } e
 *    catch (EOFException) vazio = fim do arquivo.
 *  - registrarEntrada/registrarSaida: buscar(codigo) (lança ProdutoNaoEncontradoException se não existe) -> altera o OBJETO
 *    (adicionarEstoque / retirarEstoque: qnt > 0; saída não pode passar do saldo = SaldoInsuficienteException) -> reescrever().
 *  - reescrever(): new FileOutputStream(arquivo) SEM true + escreve todos os produtos do Map. O arquivo continua com o mesmo
 *    número de registros e o mesmo tamanho (16 x qtd), só a quantidade mudou.
 *  - Sistema: do/while com switch (case 0 = sair, default = "Opção inválida"); um catch único com todas as exceções
 *    próprias + IOException; imprime e.getMessage().
 *
 * ATENÇÃO (stress test): o enunciado pede atualizar "somente o campo da quantidade no próprio arquivo". Regravar todos os
 * produtos preserva tamanho e dados, mas não é uma edição pontual. Os slides não trazem RandomAccessFile; a posição do
 * campo quantidade do registro i seria i * 16 + 4. Se a prova exigir edição pontual, explique que regravou o arquivo
 * inteiro com o mesmo conteúdo e o mesmo tamanho (a solução segura com o que a matéria deu).
 * ARMADILHAS: mudar o objeto e esquecer reescrever(); mudar a ordem dos campos na leitura; nextInt misturado com nextLine
 *   (aqui só nextInt/nextDouble: consistente).
 */

package Questao7;

import java.io.IOException;
import java.util.Scanner;

public class Sistema {

	public static void main(String[] args) {
		new Sistema();
	}

	public Sistema() {
		Scanner leitor = new Scanner(System.in);
		try {
			ListaProdutos lista = new ListaProdutos();
			int opcao = -1;
			do {
				System.out.println(exibirMenu());
				try {
					opcao = leitor.nextInt();

					switch (opcao) {

					case 1: {
						System.out.println("Código: ");
						int codigo = leitor.nextInt();
						System.out.println("Quantidade disponível: ");
						int qntDisponivel = leitor.nextInt();
						System.out.println("Preço: ");
						double preco = leitor.nextDouble();

						Produto p = new Produto(codigo, qntDisponivel, preco);
						lista.cadastrar(p);
						break;
					}

					case 2: {
						System.out.println(lista.listar());
						break;
					}

					case 3: {
						System.out.println("Código: ");
						int codigo = leitor.nextInt();
						System.out.println("Quantidade de itens entrando: ");
						int entrando = leitor.nextInt();

						lista.registrarEntrada(codigo, entrando);
						System.out.println("Entradas registradas");
						break;
					}

					case 4: {
						System.out.println("Código: ");
						int codigo = leitor.nextInt();
						System.out.println("Quantidade de itens saindo: ");
						int saindo = leitor.nextInt();

						lista.registrandoSaida(codigo, saindo);
						System.out.println("Saída registrada");
						break;
					}

					case 0: {
						System.out.println("Saindo...");
						break;
					}

					default: {
						System.out.println("Opção inválida");
						break;
					}

					}

				} catch (MenorIgual0Exception | CampoVazioException | CodigoDuplicadoException
						| ProdutoNaoEncontradoException | QuantidadeNegativaException | SaldoInsuficienteException
						| IOException e) {
					System.out.println(e.getMessage());
				}
			} while (opcao != 0);

		} catch (IOException | MenorIgual0Exception | QuantidadeNegativaException e) {
			System.out.println(e.getMessage());
		}

		leitor.close();
	}

	private String exibirMenu() {
		String texto = // depois
				"Sistema de gerenciamento de produtos:\n" + "1 - Cadastrar\n" + "2 - Listar\n"
						+ "3 - Registrar entrada\n" + "4 - Registrar saída\n" + "0 - Sair\n";

		return texto;
	}
}
