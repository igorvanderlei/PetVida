package br.edu.ufape.petvida.negocio.cadastro.exception;

public class TutorNaoExisteException extends Exception {
	private static final long serialVersionUID = 1L;
	private Long id;

	public TutorNaoExisteException(Long id) {
		super("Não existe no sistema um tutor com o id informado");
		this.id = id;
	}

	public Long getId() {
		return this.id;
	}
}
