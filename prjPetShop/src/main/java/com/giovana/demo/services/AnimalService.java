package com.giovana.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.giovana.demo.entities.Animal;
import com.giovana.demo.repositories.AnimalRepository;

@Service
public class AnimalService {

private final  AnimalRepository animalrepository;
	
	public AnimalService(AnimalRepository animalrepository) {
		this.animalrepository = animalrepository;
	}
     
	public Animal getAnimalByid(Long id) {
    	 return animalrepository.findById(id).orElse(null);
     }
     
	public List<Animal> getTodosAnimais(){
		return animalrepository.findAll();
	}
	
	public Animal salvarAnimal(Animal animal) {
		return animalrepository.save(animal);
	}
	
	public void deleteJogo(Long id) {
		animalrepository.deleteById(id);
	}
}

