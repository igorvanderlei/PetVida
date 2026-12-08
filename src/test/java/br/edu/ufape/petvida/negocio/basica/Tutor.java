package br.edu.ufape.petvida.negocio.basica;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;


@Entity
public class Tutor extends Pessoa {
	@OneToMany
	private List<Animal> animais;
	
	public Tutor() {
		animais = new ArrayList<Animal>();
	}
	
	public void cadastrarAnimal(Animal a) {
		animais.add(a);
	}

	public List<Animal> getAnimais() {
		return animais;
	}

	public void setAnimais(List<Animal> animais) {
		this.animais = animais;
	}
	
	
	
}
