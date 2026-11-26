package com.giovana.demo.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.giovana.demo.entities.Animal;
import com.giovana.demo.services.AnimalService;

import org.springframework.web.bind.annotation.CrossOrigin;
//... outros imports

@RestController
@RequestMapping("/animais")
@CrossOrigin(origins = "*") // <-- Libera requisições do front-end
public class AnimalController {

 // ... construtor e métodos GET ...

 @PostMapping("/create")
 public Animal createAnimal(
         @RequestParam("name") String name, 
         @RequestParam("tipo") String tipo,
         @RequestParam("raca") String raca,
         @RequestParam("idade") int idade,
         @RequestParam("sexo") String sexo,
         @RequestParam("tutorName") String tutorName,
         @RequestParam("thumbnail") MultipartFile thumbnail) throws IOException {
     
     byte[] imageBytes = thumbnail.getBytes();
        
     Animal animal = new Animal();
     animal.setName(name);
     animal.setTipo(tipo);
     animal.setRaca(raca);
     animal.setIdade(idade);
     animal.setSexo(sexo);
     animal.setTutorName(tutorName); // <-- Adicionado
     animal.setThumbnail(imageBytes);
     
     return animalservice.salvarAnimal(animal);
 }
}