package br.edu.ufape.petvida.negocio.cadastro;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import br.edu.ufape.petvida.negocio.basica.Animal;
import br.edu.ufape.petvida.negocio.cadastro.exception.PesoInvalidoException;

@SpringBootTest
class CadastroAnimalTest {
	@Autowired
	private InterfaceCadastroAnimal cadastroAnimal;

	@Test
	void testarPesoNegativo() {
		Animal a = new Animal();
		a.setNome("Rex");
		a.setEspecie("Cachorro");
		a.setPeso(-2.5f);

		PesoInvalidoException exception =
				assertThrows(PesoInvalidoException.class, () -> {
					cadastroAnimal.salvarAnimal(a);
				});
		assertEquals(-2.5f, exception.getPeso());
	}

	@Test
	void testarSalvarAnimalValido() throws PesoInvalidoException {
		Animal a = new Animal();
		a.setNome("Mimi");
		a.setEspecie("Gato");
		a.setPeso(4.2f);

		Animal salvo = cadastroAnimal.salvarAnimal(a);
		assertNotNull(salvo.getId());
	}
}
