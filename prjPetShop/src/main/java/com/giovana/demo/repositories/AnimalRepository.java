package com.giovana.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.giovana.demo.entities.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long>{

}