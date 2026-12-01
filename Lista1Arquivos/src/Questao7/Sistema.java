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
