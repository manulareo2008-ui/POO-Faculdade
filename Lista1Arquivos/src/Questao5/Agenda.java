package Questao5;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
//AGENDA: regras + arquivo contatos.txt. carregar() no construtor;
//cadastrar = append (true); alterar/excluir = reescrever() (sem true).
public class Agenda {
	private Map<Integer, Contato> contatos;
	private File arquivo;

	public Agenda() throws FileNotFoundException, MenorIgual0Exception, CampoVazioException {
		contatos = new HashMap<Integer, Contato>();
		arquivo = new File("contatos.txt");
		carregar();
	}

	private void carregar() throws FileNotFoundException, MenorIgual0Exception, CampoVazioException {
		if (!arquivo.exists()) {
			return;
		}
		Scanner leitor = new Scanner(arquivo);
		while (leitor.hasNextLine()) {
			String linha = leitor.nextLine();
			String[] partes = linha.split(";");
			int codigo = Integer.parseInt(partes[0]);
			Contato c = new Contato(codigo, partes[1], partes[2]);
			contatos.put(c.getCodigo(), c);
		}

		leitor.close();
	}

	public void cadastrar(Contato c) throws CampoVazioException, FileNotFoundException {
		if (c == null) {
			throw new CampoVazioException("Contato");
		}
		if (contatos.containsKey(c.getCodigo())) {
			throw new IllegalArgumentException("Já existe um contato com esse código");
		}

		contatos.put(c.getCodigo(), c);
		FileOutputStream gravar = new FileOutputStream(arquivo, true);
		PrintWriter escrever = new PrintWriter(gravar);
		escrever.println(c.umaLinha());
		escrever.close();
	}

	public String listar() {
		String texto = "";
		for (Contato contato : contatos.values()) {
			texto += contato.imprimirDados() + "\n";
		}

		return texto;
	}

	public Contato buscarPorCodigo(int codigo) {
		return contatos.get(codigo);
	}

	public boolean excluir(int codigo) throws FileNotFoundException {
		if (contatos.containsKey(codigo)) {
			contatos.remove(codigo);
			reescrever();
			return true;
		}

		return false;
	}

	public boolean alterar(int codigo, String novoNome, String novoTelefone) throws FileNotFoundException, CampoVazioException {
		if (contatos.containsKey(codigo)) {
			Contato c = contatos.get(codigo);
			if (novoNome != null) {
				c.setNome(novoNome);
			}
			if (novoTelefone != null) {
				c.setTelefone(novoTelefone);
			}
			reescrever();
			return true;
		}
		
		return false;
	}
	

	private void reescrever() throws FileNotFoundException {
		FileOutputStream gravar = new FileOutputStream(arquivo);
		PrintWriter escrever = new PrintWriter(gravar);

		for (Contato c : contatos.values()) {
			escrever.println(c.umaLinha());
		}

		escrever.close();
	}
}
