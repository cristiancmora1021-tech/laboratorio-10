package com.petmatch.mini.api.mapper;

import org.springframework.stereotype.Component;
import com.petmatch.mini.api.dto.PetRequest;
import com.petmatch.mini.api.dto.PetResponse;
import com.petmatch.mini.dto.PetForm;
import com.petmatch.mini.model.Pet;

@Component
public class PetApiMapper {

    public PetForm toForm(PetRequest request) {
        PetForm form = new PetForm();
        form.setName(request.name());
        form.setSpecies(request.species());
        form.setAge(request.age());
        form.setDescription(request.description());
        return form;
    }

    public PetResponse toResponse(Pet pet) {
        return new PetResponse(
            pet.getId(),
            pet.getName(),
            pet.getSpecies(),
            pet.getAge(),
            pet.getDescription()
        );
    }
}