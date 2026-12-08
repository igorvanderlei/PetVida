package br.edu.ufape.petvida.negocio.cadastro;

import java.util.List;

import br.edu.ufape.petvida.negocio.basica.Tutor;
import br.edu.ufape.petvida.negocio.cadastro.exception.TutorDuplicadoException;
import br.edu.ufape.petvida.negocio.cadastro.exception.TutorNaoExisteException;

public interface InterfaceCadastroTutor {

	Tutor salvarTutor(Tutor tutor) throws TutorDuplicadoException;

	List<Tutor> listarTutores();

	Tutor localizarTutorId(Long id) throws TutorNaoExisteException;

	void removerTutorId(Long id) throws TutorNaoExisteException;

}
