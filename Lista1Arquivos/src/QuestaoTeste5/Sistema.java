package QuestaoTeste5;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class Sistema {
	public static void main(String[] args) {
		new Sistema();
	}

	public Sistema() {
		Scanner leitor = new Scanner(System.in);
		try {
			ListaEquipamento lista = new ListaEquipamento();
			int opcao = -1;
			do {
				exibirMenu();
				try {
					opcao = Integer.parseInt(leitor.nextLine());

					switch (opcao) {

					case 1: {
						System.out.println("Código: ");
						int codigo = Integer.parseInt(leitor.nextLine());
						System.out.println("Patrimônio: ");
						String patrimonio = leitor.nextLine();
						System.out.println("Descrição: ");
						String descricao = leitor.nextLine();
						System.out.println("Valor: ");
						double valor = Double.parseDouble(leitor.nextLine());

						Equipamento e = new Equipamento(codigo, patrimonio, descricao, valor);
						lista.cadastrar(e);
						System.out.println("Cadastro concluido");
						break;
					}

					case 2: {
						String texto = lista.listar();

						if (texto.isEmpty()) {
							System.out.println("Cadastro vazio");
						} else {
							System.out.println(texto);
						}

						break;
					}

					case 3: {
						System.out.println("Patrimônio: ");
						String patrimonio = leitor.nextLine();

						Equipamento equipamento = lista.buscarPorPatrimonio(patrimonio);

						if (equipamento == null) {
							System.out.println("Patrimônio não cadastrado");
						} else {
							System.out.println(equipamento.imprimirDados());
						}
						break;
					}

					case 4: {
						System.out.println("Código: ");
						int codigo = Integer.parseInt(leitor.nextLine());
						System.out.println("Nova descrição (Enter para não trocar): ");
						String descricao = leitor.nextLine();
						System.out.println("Novo valor (Enter para não trocar): ");
						String textoValor = leitor.nextLine();
						double valor = 0;
						if (!textoValor.isBlank()) {
							valor = Double.parseDouble(textoValor);
						}

						if (descricao.isBlank()) {
							descricao = null;
						}
						if (lista.alterar(codigo, descricao, valor)) {
							System.out.println("Equipamento alterado");

						} else {
							System.out.println("Equipamento inexistente");
						}
						break;
					}
					
					case 5: {
						System.out.println("Código: ");
						int codigo = Integer.parseInt(leitor.nextLine());
						
						if(lista.excluir(codigo)) {
							System.out.println("Equipamento excluido");
						} else {
							System.out.println("Equipamento inexistente");
						}
						
						break;
					}
					
					case 0: {
						System.out.println("Finalizando...");
						break;
					}
					
					default:
						System.out.println("Opção inexistente");
						break;

					}
				} catch (FileNotFoundException | IllegalArgumentException | MenorIgual0Exception | CampoVazioException e) {
					System.out.println(e.getMessage());
				}
			} while (opcao != 0);
			leitor.close();
		} catch (FileNotFoundException | MenorIgual0Exception | CampoVazioException e) {
			System.out.println(e.getMessage());
		}
	}

	private void exibirMenu() {
		System.out.println("\nLista de Equipamentos");
		System.out.println("1 - Cadastrar");
		System.out.println("2 - Listar");
		System.out.println("3 - Buscar por patrimônio");
		System.out.println("4 - Alterar");
		System.out.println("5 - Excluir");
		System.out.println("0 - Sair");
	}
}