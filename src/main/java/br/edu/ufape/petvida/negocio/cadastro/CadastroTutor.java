package br.edu.ufape.petvida.negocio.cadastro;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ufape.petvida.dados.InterfaceRepositorioTutor;
import br.edu.ufape.petvida.negocio.basica.Tutor;
import br.edu.ufape.petvida.negocio.cadastro.exception.TutorDuplicadoException;
import br.edu.ufape.petvida.negocio.cadastro.exception.TutorNaoExisteException;

@Service
public class CadastroTutor implements InterfaceCadastroTutor {
	@Autowired
	private InterfaceRepositorioTutor colecaoTutor;

	public Tutor salvarTutor(Tutor tutor) throws TutorDuplicadoException {
		Tutor existente = colecaoTutor.findByCpf(tutor.getCpf());
		if (existente != null && !existente.getId().equals(tutor.getId())) {
			throw new TutorDuplicadoException(tutor.getCpf());
		}
		return colecaoTutor.save(tutor);
	}

	public List<Tutor> listarTutores() {
		return colecaoTutor.findAll();
	}

	public Tutor localizarTutorId(Long id) throws TutorNaoExisteException {
		return colecaoTutor.findById(id)
				.orElseThrow(() -> new TutorNaoExisteException(id));
	}

	public void removerTutorId(Long id) throws TutorNaoExisteException {
		if (!colecaoTutor.existsById(id)) {
			throw new TutorNaoExisteException(id);
		}
		colecaoTutor.deleteById(id);
	}
}
