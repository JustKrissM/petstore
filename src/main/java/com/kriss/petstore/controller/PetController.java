package com.kriss.petstore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kriss.petstore.model.Pet;
import com.kriss.petstore.service.PetService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/petstore")
public class PetController {

    @Autowired
    private PetService petService;

    @PostMapping("/add")
    public String addPet(@RequestBody Pet pet) {
        
            petService.savePet(pet);
        return "Pet added to store";
    }

     @GetMapping("/getById{id}")
    public Optional<Pet> getPet(@RequestParam Long id) {
        return petService.getPet(id);
    }
    
    @GetMapping("/getAll")
    public List<Pet> getAllPets() {
        return petService.getAllPets();
    }


    
    
    
}
