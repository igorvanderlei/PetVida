package br.edu.ufape.petvida.negocio.cadastro;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import br.edu.ufape.petvida.negocio.basica.Tutor;
import br.edu.ufape.petvida.negocio.cadastro.exception.TutorDuplicadoException;
import br.edu.ufape.petvida.negocio.cadastro.exception.TutorNaoExisteException;

@SpringBootTest
class CadastroTutorTest {
	@Autowired
	private InterfaceCadastroTutor cadastroTutor;

	@Test
	void testarCadastroCpfDuplicado() {
		String cpf = "111.222.333-44";
		Tutor t1 = new Tutor();
		t1.setNome("Maria");
		t1.setCpf(cpf);
		Tutor t2 = new Tutor();
		t2.setNome("João");
		t2.setCpf(cpf);

		TutorDuplicadoException exception =
				assertThrows(TutorDuplicadoException.class, () -> {
					cadastroTutor.salvarTutor(t1);
					cadastroTutor.salvarTutor(t2);
				});
		assertEquals(cpf, exception.getCpf());
		assertTrue(exception.getMessage().contains("mesmo CPF"));
	}

	@Test
	void testarLocalizarTutorInexistente() {
		TutorNaoExisteException exception =
				assertThrows(TutorNaoExisteException.class, () -> {
					cadastroTutor.localizarTutorId(9999L);
				});
		assertEquals(9999L, exception.getId());
	}
}
