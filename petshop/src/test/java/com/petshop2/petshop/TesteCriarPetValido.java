package com.petshop2.petshop;

import com.petshop2.petshop.model.Pet;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TesteCriarPetValido {

    @Test
    void deveCriarPetValido() {
        Pet pet = new Pet("Rex", 5, "Cachorro");
        assertEquals("Rex", pet.getNome());
        assertEquals(5, pet.getIdade());
        assertEquals("Cachorro", pet.getTipo());
    }
}
