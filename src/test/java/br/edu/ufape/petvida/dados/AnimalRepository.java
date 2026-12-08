package br.edu.ufape.petvida.dados;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.ufape.petvida.negocio.basica.Animal;

@Repository
public interface AnimalRepository 
	extends JpaRepository<Animal, Long>{
	
	List<Animal> findByEspecieIgnoreCase(String especie);
	List<Animal> findByNomeContainingIgnoreCase(String nome);

}
