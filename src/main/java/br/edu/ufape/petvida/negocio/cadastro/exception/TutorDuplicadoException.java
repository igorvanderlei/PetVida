package br.edu.ufape.petvida.negocio.cadastro.exception;

public class TutorDuplicadoException extends Exception {
	private static final long serialVersionUID = 1L;
	private String cpf;

	public TutorDuplicadoException(String cpf) {
		super("Já existe um tutor cadastrado com o mesmo CPF");
		this.cpf = cpf;
	}

	public String getCpf() {
		return this.cpf;
	}
}
