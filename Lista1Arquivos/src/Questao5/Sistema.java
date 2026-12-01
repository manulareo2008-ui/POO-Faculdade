package Questao5;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class Sistema {
	public static void main(String[] args) {
		new Sistema();
	}

	public Sistema() {
		Scanner leitor = new Scanner(System.in);
		try {
			Agenda agenda = new Agenda();
			int opcao = -1;
			do {
				exibirMenu();
				try {
					opcao = Integer.parseInt(leitor.nextLine());

					switch (opcao) {
					case 1: {
						System.out.println("Código: ");
						int codigo = Integer.parseInt(leitor.nextLine());
						System.out.println("Nome: ");
						String nome = leitor.nextLine();
						System.out.println("Telefone: ");
						String telefone = leitor.nextLine();

						Contato c = new Contato(codigo, nome, telefone);
						agenda.cadastrar(c);
						System.out.println("Contato cadastrado");
						break;
					}

					case 2: {
						String texto = agenda.listar();
						if (texto.isEmpty()) {
							System.out.println("Agenda vazia");
						} else {
							System.out.println(texto);
						}
						break;
					}

					case 3: {
						System.out.println("Código: ");
						int codigo = Integer.parseInt(leitor.nextLine());
						Contato c = agenda.buscarPorCodigo(codigo);
						if (c == null) {
							System.out.println("Contato não encontrado");
						} else {
							System.out.println(c.imprimirDados());
						}
						break;
					}

					case 4: {
						System.out.println("Código: ");
						int codigo = Integer.parseInt(leitor.nextLine());
						System.out.println("Novo nome (Enter para manter): ");
						String nome = leitor.nextLine();
						System.out.println("Novo telefone (Enter para manter): ");
						String telefone = leitor.nextLine();

						if (nome.isBlank()) {
							nome = null;
						}
						if (telefone.isBlank()) {
							telefone = null;
						}
						if (agenda.alterar(codigo, nome, telefone)) {
							System.out.println("Contato alterado");
						} else {
							System.out.println("Contato inexistente");
						}
						break;
					}

					case 5: {
						System.out.println("Código: ");
						int codigo = Integer.parseInt(leitor.nextLine());

						if (agenda.excluir(codigo)) {
							System.out.println("Contato excluido");
						} else {
							System.out.println("Contato inexistente");
						}
						break;
					}

					case 0:
						System.out.println("Saindo...");
						break;

					default:
						System.out.println("Opção inexistente");
					}
				} catch (FileNotFoundException | IllegalArgumentException e) {
					System.out.println(e.getMessage());
				}
			} while (opcao != 0);
			leitor.close();
		} catch (FileNotFoundException | MenorIgual0Exception | CampoVazioException e) {
			System.out.println(e.getMessage());
		}
	}

	private void exibirMenu() {
		System.out.println("\n===== AGENDA =====");
		System.out.println("1 - Cadastrar");
		System.out.println("2 - Listar");
		System.out.println("3 - Buscar por código");
		System.out.println("4 - Alterar");
		System.out.println("5 - Excluir");
		System.out.println("0 - Sair");
	}
}