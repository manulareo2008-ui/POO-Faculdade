package Questao6;
//MEDICAO: código (>0), temperatura, validada. 
//Valida no setter (MenorIgual0Exception). imprimirDados() devolve texto; não imprime.
public class Medicao {
	private int codigo;
	private double temperatura;
	private boolean validada;
	
	public Medicao(int codigo, double temperatura, boolean validada) throws MenorIgual0Exception {
		setCodigo(codigo);
		setTemperatura(temperatura);
		setValidada(validada);
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) throws MenorIgual0Exception {
		if(codigo <= 0) {
			throw new MenorIgual0Exception("Código"); 
		}
		this.codigo = codigo;
	}

	public double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
	}

	public boolean isValidada() {
		return validada;
	}

	public void setValidada(boolean validada) {
		this.validada = validada;
	}
	
	
	public String imprimirDados() {
		return "Código: " + getCodigo() + " - Temperatura: " + getTemperatura() + " - Foi validada: " + isValidada();
	}
}
