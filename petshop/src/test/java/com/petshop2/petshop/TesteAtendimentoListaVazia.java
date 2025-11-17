package com.petshop2.petshop;

import org.junit.jupiter.api.Test;

import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.model.Pet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;


public class TesteAtendimentoListaVazia {
    @Test
    void ParaServicosVazio() {
        Pet pet = new Pet("Luna", 3, "Gato");

        assertThrows(IllegalArgumentException.class, () -> {
            new Atendimento(pet, List.of());
        });
    }
}
