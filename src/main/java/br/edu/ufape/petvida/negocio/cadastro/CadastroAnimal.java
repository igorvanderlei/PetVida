package br.edu.ufape.petvida.negocio.cadastro;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ufape.petvida.dados.AnimalRepository;
import br.edu.ufape.petvida.negocio.basica.Animal;
import br.edu.ufape.petvida.negocio.cadastro.exception.AnimalNaoExisteException;
import br.edu.ufape.petvida.negocio.cadastro.exception.PesoInvalidoException;

@Service
public class CadastroAnimal implements InterfaceCadastroAnimal {
	@Autowired
	private AnimalRepository colecaoAnimal;

	public Animal salvarAnimal(Animal animal) throws PesoInvalidoException {
		if (animal.getPeso() < 0) {
			throw new PesoInvalidoException(animal.getPeso());
		}
		return colecaoAnimal.save(animal);
	}

	public List<Animal> listarAnimais() {
		return colecaoAnimal.findAll();
	}

	public List<Animal> procurarAnimaisEspecie(String especie) {
		return colecaoAnimal.findByEspecieIgnoreCase(especie);
	}

	public Animal localizarAnimalId(Long id) throws AnimalNaoExisteException {
		return colecaoAnimal.findById(id)
				.orElseThrow(() -> new AnimalNaoExisteException(id));
	}

	public void removerAnimalId(Long id) throws AnimalNaoExisteException {
		if (!colecaoAnimal.existsById(id)) {
			throw new AnimalNaoExisteException(id);
		}
		colecaoAnimal.deleteById(id);
	}
}
