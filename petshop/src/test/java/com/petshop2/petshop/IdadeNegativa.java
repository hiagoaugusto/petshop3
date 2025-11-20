package com.petshop2.petshop;

import com.petshop2.petshop.model.Pet;
import com.petshop2.petshop.servico.ServicoPet;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IdadeNegativa {

    @Test
    void listaDePetsNaoDeveTerIdadeNegativa() {
        ServicoPet petService = new ServicoPet();

        for (Pet pet : petService.listarPets()) {
            assertTrue(pet.getIdade() >= 0);
        }
    }
}