package br.edu.ufape.petvida.negocio.cadastro;

import java.util.List;

import br.edu.ufape.petvida.negocio.basica.Animal;
import br.edu.ufape.petvida.negocio.cadastro.exception.AnimalNaoExisteException;
import br.edu.ufape.petvida.negocio.cadastro.exception.PesoInvalidoException;

public interface InterfaceCadastroAnimal {

	Animal salvarAnimal(Animal animal) throws PesoInvalidoException;

	List<Animal> listarAnimais();

	List<Animal> procurarAnimaisEspecie(String especie);

	Animal localizarAnimalId(Long id) throws AnimalNaoExisteException;

	void removerAnimalId(Long id) throws AnimalNaoExisteException;

}
