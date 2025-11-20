package com.petshop2.petshop;

import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.servico.ServicoPet;
import com.petshop2.petshop.servico.AtendimentoService;
import com.petshop2.petshop.model.Pet;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Servicovalido {
    @Test
    void deveCriarServicoValido() {
        AtendimentoService service = new AtendimentoService();
        Pet pet = new Pet("Rex", 3, "Cachorro");

        var atendimento = service.realizarAtendimento(pet);

        Servico s = atendimento.getServicos().get(0);
        assertEquals(1, s.getId());
        assertEquals("Banho", s.getNome());
        assertEquals(30.0, s.getPreco());
    }
}
