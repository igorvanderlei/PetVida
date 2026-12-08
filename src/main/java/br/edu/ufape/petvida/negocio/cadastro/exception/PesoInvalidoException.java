package br.edu.ufape.petvida.negocio.cadastro.exception;

public class PesoInvalidoException extends Exception {
	private static final long serialVersionUID = 1L;
	private float peso;

	public PesoInvalidoException(float peso) {
		super("O peso do animal não pode ser negativo");
		this.peso = peso;
	}

	public float getPeso() {
		return this.peso;
	}
}
