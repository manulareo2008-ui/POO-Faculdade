package Questao6;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
//LISTAMEDICOES: carregar() lê medicoes.dat até EOFException; 
//cadastrar() grava em append (true) e adiciona na lista; mediaValidadas().
public class ListaMedicoes {
	private List<Medicao> medicoes;
	private File arquivo;

	public ListaMedicoes() throws MenorIgual0Exception, IOException {
		medicoes = new ArrayList<Medicao>();
		arquivo = new File("medicoes.dat");
		carregar();
	}

	private void carregar() throws MenorIgual0Exception, IOException {
		if (!arquivo.exists()) {
			return;
		}
		try (FileInputStream fis = new FileInputStream(arquivo); DataInputStream dis = new DataInputStream(fis)) {
			while (true) {
				int codigo = dis.readInt();
				double temperatura = dis.readDouble();
				boolean validada = dis.readBoolean();

				medicoes.add(new Medicao(codigo, temperatura, validada));
			}
		} catch (EOFException e) {
		}
	}

	public void cadastrar(Medicao m) throws IOException {
		try (FileOutputStream fos = new FileOutputStream(arquivo, true);
				DataOutputStream dos = new DataOutputStream(fos)) {
			dos.writeInt(m.getCodigo());
			dos.writeDouble(m.getTemperatura());
			dos.writeBoolean(m.isValidada());
		}
		medicoes.add(m);
	}

	public String listar() {
		String lista = "";
		for (Medicao m : medicoes) {
			lista += m.imprimirDados() + "\n";
		}

		return lista;
	}

	public double mediaValidadas() throws NenhumaMedicaoValidadaException {
		double soma = 0;
		int validados = 0;
		for (Medicao m : medicoes) {
			if (m.isValidada()) {
				soma += m.getTemperatura();
				validados++;
			}
		}

		if(validados == 0) {
			throw new NenhumaMedicaoValidadaException();
		} 
		
		return soma / validados;
	}
}
