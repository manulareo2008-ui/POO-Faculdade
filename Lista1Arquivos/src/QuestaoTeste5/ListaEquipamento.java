package QuestaoTeste5;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class ListaEquipamento {
	private Map<Integer, Equipamento> equipamentos;
	private File arquivo;

	public ListaEquipamento() throws FileNotFoundException, MenorIgual0Exception, CampoVazioException {
		equipamentos = new HashMap<Integer, Equipamento>();
		arquivo = new File("equipamentos.txt");
		carregar();
	}

	public void cadastrar(Equipamento e) throws FileNotFoundException, CampoVazioException {
		if (e == null) {
			throw new CampoVazioException("Equipamento");
		}
		if (equipamentos.containsKey(e.getCodigo())) {
			throw new IllegalArgumentException("Código já cadastrado");
		}

		if (buscarPorPatrimonio(e.getPatrimonio()) != null) {
			throw new IllegalArgumentException("Patrimônio já cadastrado");
		}

		equipamentos.put(e.getCodigo(), e);
		FileOutputStream gravar = new FileOutputStream(arquivo, true);
		PrintWriter escrever = new PrintWriter(gravar);
		escrever.println(e.umaLinha());
		escrever.close();
	}

	public String listar() {
		if (equipamentos.isEmpty()) {
			return "";
		}

		String lista = "";
		double media = 0;
		for (Equipamento e : equipamentos.values()) {
			lista += e.imprimirDados() + "\n";
			media += e.getValor();
		}

		return lista + "\nMédia: " + media / equipamentos.size();
	}

	public Equipamento buscarPorPatrimonio(String patrimonio) {

		for (Equipamento e : equipamentos.values()) {
			if (e.getPatrimonio().equalsIgnoreCase(patrimonio)) {
				return e;
			}
		}

		return null;
	}

	public boolean alterar(int codigo, String novaDescricao, double novoValor)
			throws FileNotFoundException, MenorIgual0Exception, CampoVazioException {
		if (equipamentos.containsKey(codigo)) {
			Equipamento e = equipamentos.get(codigo);

			if (novoValor != 0) {
				e.setValor(novoValor);
			}

			if (novaDescricao != null) {
				e.setDescricao(novaDescricao);
			}

			reescrever();
			return true;

		}

		return false;
	}

	public boolean excluir(int codigo) throws FileNotFoundException {
		if (equipamentos.containsKey(codigo)) {
			equipamentos.remove(codigo);
			reescrever();
			return true;
		}

		return false;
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
			double valor = Double.parseDouble(partes[3]);
			Equipamento e = new Equipamento(codigo, partes[1], partes[2], valor);
			equipamentos.put(codigo, e);
		}
		leitor.close();
	}

	private void reescrever() throws FileNotFoundException {
		FileOutputStream gravar = new FileOutputStream(arquivo);
		PrintWriter escrever = new PrintWriter(gravar);

		for (Equipamento e : equipamentos.values()) {
			escrever.println(e.umaLinha());
		}

		escrever.close();
	}
}
