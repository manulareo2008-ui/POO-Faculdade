package Questao5;

import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * QUESTÃO 5 — Agenda de contatos em arquivo TEXTO (o padrão da professora, em 3 camadas)
 *
 * ENUNCIADO (resumo): agenda que grava em contatos.txt, um registro por linha: codigo;nome;telefone. Menu: cadastrar,
 * listar, buscar por código, alterar e excluir. Código único. Na alteração preserva o código e permite mudar nome ou
 * telefone. Após alterar ou excluir, regravar o arquivo. Se o arquivo não existir, iniciar com a agenda vazia.
 *
 * AS 3 CAMADAS (ordem de dependência: base primeiro):
 *   Contato  = dado + validação (setters lançam MenorIgual0Exception / CampoVazioException; nome e telefone sem ";"
 *              porque ";" é o separador do arquivo). umaLinha() monta "codigo;nome;telefone". NUNCA imprime.
 *   Agenda   = regras + arquivo. Map<Integer, Contato> (chave = código: achar/remover/checar duplicado rápido).
 *   Sistema  = menu e Scanner. main só faz new Sistema(). É a única classe que imprime.
 *
 * COMO O ARQUIVO É TRATADO (o ponto mais cobrado):
 *  - carregar() é PRIVATE, roda UMA vez no construtor da Agenda. Se !arquivo.exists() -> return (agenda vazia; não cria
 *    arquivo vazio). Senão: Scanner linha a linha, split(";"), new Contato(...) e put no Map.
 *  - cadastrar = APPEND: valida (null / código repetido) -> put no Map -> new FileOutputStream(arquivo, true) + PrintWriter
 *    -> println(c.umaLinha()) -> close(). O "true" é o que preserva as linhas antigas.
 *  - alterar / excluir = REGRAVAR TUDO: mexe no Map (e no objeto) e chama reescrever(): new FileOutputStream(arquivo)
 *    SEM true (recria o arquivo) e escreve todos os contatos do Map. Chamar c.setNome() sozinho muda só a memória:
 *    sem reescrever(), o arquivo fica desatualizado (erro clássico).
 *  - alterar: parâmetro null = "mantém"; o Sistema converte Enter em branco para null com isBlank().
 *  - Sistema: do { menu; opcao = Integer.parseInt(leitor.nextLine()); switch ... } while (opcao != 0). Um try por operação;
 *    "default" = opção inexistente. Lemos tudo com nextLine() para não deixar "\n" pendente no buffer.
 *
 * TRATAMENTO NO MENU: aqui MenorIgual0Exception e CampoVazioException estendem IllegalArgumentException (unchecked), por isso o
 * catch interno (FileNotFoundException | IllegalArgumentException) já os pega: dado inválido mostra a mensagem e VOLTA ao menu.
 * Se as suas exceções forem checked (extends Exception), inclua-as nesse catch interno, senão caem no catch externo e encerram o programa.
 * ARMADILHAS: FileOutputStream sem "true" no cadastrar apaga a agenda; esquecer close(); esquecer reescrever() após alterar.
 */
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