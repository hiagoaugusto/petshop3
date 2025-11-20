package com.petshop2.petshop.servico;
import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.model.Pet;
import com.petshop2.petshop.model.Servico;

import java.util.List;

public class ServicoPet {
    private List<Pet> pets = List.of(
            new Pet("Rex", 3, "Cachorro"),
            new Pet("Mia", 2, "Gato"),
            new Pet("Luna", 1, "Cachorro"),
            new Pet("Picolé", 0, "Gato")
    );

    public List<Pet> listarPets() {
        return pets;
    }
}
