package com.petshop2.petshop;


import org.junit.jupiter.api.Test;

import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.model.Pet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TesteAtendimentoValido {
    @Test
    void deveCriarAtendimentoComSucesso() {
        Pet pet = new Pet("Luna", 3, "Gato");
        Servico s1 = new Servico(1, "Banho", 40);
        Servico s2 = new Servico(2, "Tosa", 50);

        Atendimento a = new Atendimento(pet, List.of(s1, s2));

        assertEquals(90.0, a.getValorTotal());
        assertEquals(2, a.getServicos().size());
        assertEquals("Luna", a.getPet().getNome());
    }
}
