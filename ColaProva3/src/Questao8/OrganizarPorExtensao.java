package Questao8;

import java.util.Scanner;
import java.io.File;

/*
 * QUESTÃO 8 — Organizar os arquivos de uma pasta por extensão
 *
 * ENUNCIADO (resumo): pedir o caminho de uma pasta; criar subpastas por extensão (pdf, png, txt...) e MOVER para elas
 * os arquivos que estão DIRETAMENTE na pasta. Maiúscula e minúscula vão para a mesma pasta; sem extensão vai para
 * "sem_extensao". Se já houver arquivo com o mesmo nome no destino, usar sufixo (relatorio_2.pdf). Não mexer no que já
 * está em subpastas. No fim, listar movidos, destinos e falhas.
 *
 * COMO O CÓDIGO FUNCIONA (na ordem em que roda):
 *  1. pasta.listFiles() -> null = falha na listagem (avisa e sai); senão percorre cada item.
 *  2. if (!f.isFile()) continue  -> subpastas são ignoradas (é isso que "preserva o que já estava em subpastas").
 *  3. Extensão: nome.lastIndexOf('.') acha o último ponto. ponto <= 0 = não tem extensão (inclui arquivo oculto ".algo").
 *     toLowerCase() agrupa PDF e pdf na mesma pasta.
 *  4. Cria a pasta de destino SÓ se não existe (mkdir; se devolver false, registra falha e passa ao próximo).
 *  5. while (destino.exists()) -> troca o nome para base_2.ext, base_3.ext... até achar um nome livre.
 *  6. f.renameTo(destino) é o que MOVE o arquivo. Devolve false (sem exceção) se falhar -> vai para "falhas".
 *
 * ARMADILHAS: renameTo não lança exceção, só devolve false (confira o retorno); new File não cria nada;
 *   mkdir cria só o último nível (aqui basta: a pasta-base já existe); a pasta de destino pode já existir (reaproveita).
 * PARA ADAPTAR: "agrupar por tamanho/ano" -> mude só o cálculo da String 'extensao' (ex.: f.length() / 1024).
 *   "copiar em vez de mover" -> troque renameTo por cópia de bytes (ver copiar() em Questao10/BackupBiblioteca).
 */
public class OrganizarPorExtensao {

	public void organizar(File pasta) {
		File[] itens = pasta.listFiles();
		if (itens == null) {
			System.out.println("Falha na listagem");
			return;
		}
		String movidos = "";
		String falhas = "";
		for (File f : itens) {
			if (!f.isFile()) {
				continue; // só arquivos da pasta; subpastas ficam como estão
			}
			String nome = f.getName();
			int ponto = nome.lastIndexOf('.');
			boolean semExtensao = ponto <= 0; // sem ponto (ou arquivo oculto ".algo")
			String extensao = semExtensao ? "sem_extensao" : nome.substring(ponto + 1).toLowerCase();
			String base = semExtensao ? nome : nome.substring(0, ponto);
			String ponto_ext = semExtensao ? "" : nome.substring(ponto);

			File destinoPasta = new File(pasta, extensao);
			if (!destinoPasta.exists() && !destinoPasta.mkdir()) {
				falhas += nome + " (não criou a pasta " + extensao + ")\n";
				continue;
			}
			File destino = new File(destinoPasta, nome);
			int n = 2;
			while (destino.exists()) { // já existe: relatorio_2.pdf, relatorio_3.pdf...
				destino = new File(destinoPasta, base + "_" + n + ponto_ext);
				n++;
			}
			if (f.renameTo(destino)) { // renameTo MOVE; devolve false (sem exceção) se falhar
				movidos += nome + " -> " + destino.getPath() + "\n";
			} else {
				falhas += nome + " (renameTo falhou)\n";
			}
		}
		System.out.println("Movidos:\n" + movidos);
		System.out.println("Falhas:\n" + falhas);
	}

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		System.out.print("Caminho da pasta: ");
		new OrganizarPorExtensao().organizar(new File(leitor.nextLine()));
		leitor.close();
	}
}
