package br.edu.ufape.petvida.dados;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.edu.ufape.petvida.negocio.basica.Tutor;

@Repository
public interface InterfaceRepositorioTutor 
	extends JpaRepository<Tutor, Long>{
	
	Tutor findByCpf(String cpf);
	
	

}
