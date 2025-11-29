package com.kriss.petstore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kriss.petstore.model.Pet;
import com.kriss.petstore.repository.PetRepository;



@Service
public class PetServiceImpl implements PetService{

    @Autowired
    private final PetRepository petRepo;

    public PetServiceImpl(PetRepository petRepo){
        this.petRepo=petRepo;
    }

    
    @Override
    public Pet savePet(Pet pet) {
         return petRepo.save(pet);
    }

    @Override
    public Optional<Pet> getPet(Long id){

        return petRepo.findById(id);
    }
    
    @Override
    public List<Pet> getAllPets(){
        return petRepo.findAll();
    }
    
}
