package com.petshop2.petshop;

import com.petshop2.petshop.model.Pet;
import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.servico.ServicoPet;
import com.petshop2.petshop.servico.AtendimentoService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TesteCriarPetValido {

    @Test
    void deveCriarPetValido() {
        ServicoPet servicoPet = new ServicoPet();

        Pet pet = servicoPet.listarPets().get(0);

        assertNotNull(pet.getNome());
        assertTrue(pet.getIdade() >= 0);
        assertNotNull(pet.getTipo());

        assertEquals("Rex", pet.getNome());
        assertEquals(3, pet.getIdade());
        assertEquals("Cachorro", pet.getTipo(),
                "O primeiro pet da lista foi alterado! Ele deve permanecer como Rex, 3 anos, Cachorro.");
    }

    }

