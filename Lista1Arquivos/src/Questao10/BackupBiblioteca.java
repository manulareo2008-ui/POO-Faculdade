package Questao10;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

/*
 * QUESTÃO 10 (parte 2) — Salvar com arquivo temporário + cópia de segurança datada; listar, restaurar, excluir
 *
 * ENUNCIADO (resumo): ao salvar a Biblioteca, gravar primeiro num ARQUIVO TEMPORÁRIO; se já existe o principal, criar
 * uma cópia com data e hora no nome ANTES de substituí-lo; se a gravação temporária ou a cópia falhar, o principal
 * fica intacto. Listar cópias (nome, data, tamanho) da mais recente para a mais antiga. Restaurar uma cópia só depois
 * de verificar que ela desserializa como Biblioteca. Excluir cópia com confirmação e informar o resultado.
 *
 * COMO O CÓDIGO FUNCIONA:
 *  - salvarSeguro: (1) b.salvar(temp)  -> se falhar, lança IOException e o principal nem foi tocado;
 *                  (2) copiar(principal, copia .bak com yyyyMMdd_HHmmss) -> se falhar, principal intacto;
 *                  (3) principal.delete() e temp.renameTo(principal)  -> a troca só acontece depois de 1 e 2 terem dado certo.
 *    No Windows renameTo NÃO substitui um arquivo existente: por isso o delete antes (já existe o backup).
 *  - copiar: readAllBytes() lê o arquivo inteiro (slide 10) e write(byte[]) grava; try-with-resources fecha os dois streams.
 *  - listarCopias: listFiles() filtrando isFile() e terminação ".bak"; Arrays.sort com a lambda compara lastModified()
 *    em ordem decrescente (a lambda pode ser copiada sem decorar). mostrarCopias imprime nome | data | bytes.
 *  - restaurar: Biblioteca.carregar(copia) é o TESTE de desserialização (lança exceção se corrompida); só então copia
 *    por cima do principal.
 *  - excluirComConfirmacao: pergunta s/n; File.delete() devolve boolean (false = falhou, sem exceção): informe o resultado.
 *
 * DEPENDE DE: Biblioteca (com salvar(File) e static carregar(File)), Livro e Emprestimo, que já estão neste pacote.
 * ARMADILHAS: nunca gravar direto no principal (um erro no meio deixa o arquivo corrompido); ObjectOutputStream não
 *   permite append; delete/renameTo devolvem false em vez de lançar exceção.
 * COMO TESTAR: Biblioteca b = new Biblioteca(); BackupBiblioteca.salvarSeguro(b, new File("biblioteca.ser")); rode 2 vezes
 *   (1ª cria, 2ª gera .bak); BackupBiblioteca.mostrarCopias(new File(".")).
 */
public class BackupBiblioteca {

	// bytes de um arquivo para outro (slide 10: readAllBytes e write(byte[]))
	private static void copiar(File origem, File destino) throws IOException {
		try (FileInputStream in = new FileInputStream(origem); FileOutputStream out = new FileOutputStream(destino)) {
			out.write(in.readAllBytes());
		}
	}

	// 1) grava no temporário  2) copia o principal para backup datado  3) troca
	public static void salvarSeguro(Biblioteca b, File principal) throws IOException {
		File temp = new File(principal.getPath() + ".tmp");
		b.salvar(temp); // se falhar aqui, o principal nem foi tocado
		if (principal.exists()) {
			String carimbo = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			File copia = new File(principal.getPath() + "_" + carimbo + ".bak");
			copiar(principal, copia); // se falhar aqui, o principal continua intacto
			// no Windows renameTo NÃO substitui um arquivo existente: apague antes
			if (!principal.delete()) {
				throw new IOException("Não foi possível substituir o arquivo principal");
			}
		}
		if (!temp.renameTo(principal)) {
			throw new IOException("Não foi possível renomear o temporário");
		}
	}

	// cópias da mais recente para a mais antiga
	public static File[] listarCopias(File pasta) {
		File[] todos = pasta.listFiles();
		if (todos == null) {
			return new File[0];
		}
		int n = 0;
		File[] copias = new File[todos.length];
		for (File f : todos) {
			if (f.isFile() && f.getName().endsWith(".bak")) {
				copias[n++] = f;
			}
		}
		copias = Arrays.copyOf(copias, n);
		// ordena pela data de modificação, decrescente (pode copiar sem decorar a sintaxe)
		Arrays.sort(copias, (x, y) -> Long.compare(y.lastModified(), x.lastModified()));
		return copias;
	}

	public static void mostrarCopias(File pasta) {
		for (File f : listarCopias(pasta)) {
			System.out.println(f.getName() + " | " + new Date(f.lastModified()) + " | " + f.length() + " bytes");
		}
	}

	// só restaura se a cópia consegue ser desserializada como Biblioteca
	public static void restaurar(File copia, File principal) throws IOException, ClassNotFoundException {
		Biblioteca.carregar(copia); // lança exceção se a cópia estiver corrompida
		copiar(copia, principal);
	}

	public static boolean excluirComConfirmacao(File copia, Scanner leitor) {
		System.out.println("Excluir " + copia.getName() + "? (s/n)");
		if (leitor.nextLine().equalsIgnoreCase("s")) {
			boolean ok = copia.delete(); // devolve false se não conseguiu
			System.out.println(ok ? "Cópia excluída" : "Falha ao excluir");
			return ok;
		}
		System.out.println("Operação cancelada");
		return false;
	}
}
