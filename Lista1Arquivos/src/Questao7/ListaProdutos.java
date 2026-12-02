package Questao7;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
//LISTAPRODUTOS: Map por código; 
//arquivo estoque.dat com registro de 16 bytes; cadastrar = append; entrada/saída = reescrever().
public class ListaProdutos {
	private Map<Integer, Produto> produtos;
	private File arquivo;

	public ListaProdutos() throws IOException, MenorIgual0Exception, QuantidadeNegativaException {
		produtos = new HashMap<Integer, Produto>();
		arquivo = new File("estoque.dat");
		carregar();
	}

	public void cadastrar(Produto p) throws CampoVazioException, IOException, CodigoDuplicadoException {
		if (p == null) {
			throw new CampoVazioException("Produto");
		}
		if (produtos.containsKey(p.getCodigo())) {
			throw new CodigoDuplicadoException();
		}
		try (FileOutputStream fos = new FileOutputStream(arquivo, true);
				DataOutputStream dos = new DataOutputStream(fos)) {
			dos.writeInt(p.getCodigo());
			dos.writeInt(p.getQntDisponivel());
			dos.writeDouble(p.getPreco());
		}

		produtos.put(p.getCodigo(), p);
	}

	public String listar() {
		if (produtos.isEmpty()) {
			return "Nenhum produto cadastrado";
		}
		String lista = "";
		for (Produto p : produtos.values()) {
			lista += p.imprimirDados() + "\n";
		}

		return lista;
	}

	private void carregar() throws IOException, MenorIgual0Exception, QuantidadeNegativaException {
		if (!arquivo.exists()) {
			return;
		}

		try (FileInputStream fis = new FileInputStream(arquivo); DataInputStream dis = new DataInputStream(fis)) {
			while (true) {
				int codigo = dis.readInt();
				int qntDisponivel = dis.readInt();
				double valor = dis.readDouble();

				Produto p = new Produto(codigo, qntDisponivel, valor);
				produtos.put(p.getCodigo(), p);
			}
		} catch (EOFException e) {
		}
	}

	private void reescrever() throws IOException {

		try (FileOutputStream fos = new FileOutputStream(arquivo); DataOutputStream dos = new DataOutputStream(fos)) {
			for (Produto p : produtos.values()) {
				dos.writeInt(p.getCodigo());
				dos.writeInt(p.getQntDisponivel());
				dos.writeDouble(p.getPreco());
			}
		}
	}

	public void registrarEntrada(int codigo, int qnt)
			throws MenorIgual0Exception, ProdutoNaoEncontradoException, IOException {
		Produto p = buscar(codigo);
		p.adicionarEstoque(qnt);
		reescrever();
	}

	public void registrandoSaida(int codigo, int qnt) throws MenorIgual0Exception, SaldoInsuficienteException, ProdutoNaoEncontradoException, IOException {
		Produto p = buscar(codigo);
		p.retirarEstoque(qnt);
		reescrever();
	}

	public Produto buscar(int codigo) throws ProdutoNaoEncontradoException {
		Produto p = produtos.get(codigo);
		if (p == null) {
			throw new ProdutoNaoEncontradoException();
		}
		return p;
	}
}
