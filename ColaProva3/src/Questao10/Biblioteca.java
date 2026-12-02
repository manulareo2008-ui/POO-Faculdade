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

/*
 * QUESTÃO 10 (parte 1) — Biblioteca com SERIALIZAÇÃO (biblioteca.ser)
 *
 * ENUNCIADO (resumo): classes Livro, Emprestimo e Biblioteca. A biblioteca guarda a coleção de livros e o histórico de
 * empréstimos. Cadastrar livros, consultar os disponíveis, registrar empréstimo e devolução; impedir novo empréstimo de
 * livro já emprestado. Serializar o objeto Biblioteca em biblioteca.ser; ao iniciar, carregar o estado salvo; se o
 * arquivo não existir, começar com biblioteca vazia.
 *
 * O QUE É SERIALIZAÇÃO: transformar o objeto inteiro (com tudo o que ele referencia) em bytes, e o contrário na leitura.
 *  - implements Serializable é uma interface de MARCAÇÃO (não tem métodos): só autoriza o Java a serializar.
 *    TODAS as classes do grafo precisam dela (Biblioteca, Livro, Emprestimo), senão NotSerializableException ao gravar.
 *  - private static final long serialVersionUID = 1L; versiona a classe. Se o arquivo foi gravado com outra versão,
 *    a leitura lança InvalidClassException. Sem declarar, o Java calcula um número pelo conteúdo da classe: mexer na
 *    classe invalida arquivos antigos.
 *  - transient = campo NÃO gravado (volta null/0). static nunca é gravado. O construtor NÃO roda na leitura.
 *
 * COMO O CÓDIGO FUNCIONA:
 *  - salvar(File): try (FileOutputStream + ObjectOutputStream) { oos.writeObject(this); }   UM writeObject grava a
 *    Biblioteca inteira: o Map de livros e a lista de empréstimos vão junto.
 *  - static carregar(File): se !exists() devolve new Biblioteca() (vazia); senão
 *    (Biblioteca) ois.readObject() com CAST. Lança IOException e ClassNotFoundException (classe desconhecida).
 *    É static porque ainda NÃO existe objeto Biblioteca: ela é quem cria e devolve o objeto.
 *  - ObjectOutputStream NÃO faz append: cada novo stream escreve um cabeçalho (4 bytes); gravar com "true" e ler depois dá
 *    StreamCorruptedException. Para salvar de novo, regrave o objeto inteiro (sem true).
 *  - Regras: emprestar(codigo, data) acha o livro, cria o Emprestimo PRIMEIRO (valida data) e só depois livro.emprestar()
 *    (lança LivroJaEmprestadoException); assim um dado inválido não deixa o livro marcado como emprestado.
 *
 * ARMADILHAS: esquecer Serializable em uma das classes; usar Scanner/DataInputStream para ler o .ser; fazer vários readObject
 *   para um único writeObject; esquecer o cast.
 * PARTE 2 (cópia de segurança com data, listar, restaurar, excluir): arquivo BackupBiblioteca.java (no ZIP).
 */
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
