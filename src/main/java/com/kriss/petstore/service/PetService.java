package com.kriss.petstore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.kriss.petstore.model.Pet;

@Service
public interface PetService {
 
   public Pet  savePet(Pet pet);

   public Optional<Pet> getPet(Long id);

   public List<Pet> getAllPets();
}
