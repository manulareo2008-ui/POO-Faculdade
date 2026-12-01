package Questao10;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Biblioteca implements Serializable {
	private static final long serialVersionUID = 1L;
	private Map<Integer, Livro> listaLivros;
	private List<Emprestimo> listaEmprestimos;

	public Biblioteca() {
		listaLivros = new HashMap<Integer, Livro>();
		listaEmprestimos = new ArrayList<Emprestimo>();
	}

	public void cadastrarLivro(Livro l) throws CampoVazioException, LivroJaEstaNaListaException {
		if (l == null) {
			throw new CampoVazioException("Livro");
		}
		if (listaLivros.containsKey(l.getCodigo())) {
			throw new LivroJaEstaNaListaException();
		}
		listaLivros.put(l.getCodigo(), l);
	}

	public String livrosDisponiveis() {
		String disponiveis = "";
		int qnt = 0;
		for (Livro l : listaLivros.values()) {
			if (!l.isEmprestado()) {
				disponiveis += l.getCodigo() + " - " + l.getTitulo() + "\n";
				qnt++;
			}
		}
		if (qnt == 0) {
			return "Nenhum livro disponível";
		}

		return disponiveis;
	}

	public void emprestar(int codigo, String data) throws CampoVazioException, EmprestimoJaCadastradoException, LivroNaoEncontradoException, MenorIgual0Exception, LivroJaEmprestadoException {
		Livro l = listaLivros.get(codigo);
		if(l == null) {
			throw new LivroNaoEncontradoException();
		}
		
		Emprestimo e = new Emprestimo(listaEmprestimos.size() + 1, l, data);
		l.emprestar();
		listaEmprestimos.add(e);
	}

	public void devolucao(Livro l) {

	}

	public static Biblioteca carregar(File arquivo) throws IOException, ClassNotFoundException {
		if (!arquivo.exists()) {
			return new Biblioteca();
		}
		try (FileInputStream fis = new FileInputStream(arquivo); ObjectInputStream ois = new ObjectInputStream(fis)) {
			return (Biblioteca) ois.readObject();
		}
	}

	public void salvar(File f) throws FileNotFoundException, IOException {
		try(FileOutputStream fos = new FileOutputStream(f);
				ObjectOutputStream oos = new ObjectOutputStream(fos)) {
			oos.writeObject(this);
		}
	}
	
	public void devolver(int codigo, String data) throws LivroNaoEncontradoException, CampoVazioException, LivroNaoEstaEmprestadoException {
		Livro livro = listaLivros.get(codigo);
		if(livro == null) {
			throw new LivroNaoEncontradoException();
		}
		 boolean achou = false;
		for(Emprestimo emprestimo: listaEmprestimos) {
			if(emprestimo.getLivro().getCodigo() == livro.getCodigo() && emprestimo.getDataDevolucao() == null) {
				emprestimo.devolver(data);
				achou = true;
			}
		}
		if(achou == false) {
			throw new LivroNaoEstaEmprestadoException();
		}
	}
}
