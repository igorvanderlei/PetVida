package br.edu.ufape.petvida.negocio.cadastro.exception;

public class AnimalNaoExisteException extends Exception {
	private static final long serialVersionUID = 1L;
	private Long id;

	public AnimalNaoExisteException(Long id) {
		super("Não existe no sistema um animal com o id informado");
		this.id = id;
	}

	public Long getId() {
		return this.id;
	}
}
