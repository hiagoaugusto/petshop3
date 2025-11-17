package com.petshop2.petshop;
import com.petshop2.petshop.servico.AtendimentoService;
import org.junit.jupiter.api.Test;

import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.model.Pet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class TestePetFilhoteNaoTosa {
    @Test
    void filhoteNaoPodeFazerTosa() {
        AtendimentoService service = new AtendimentoService();

        Pet pet = new Pet("Bobby", 0, "Cachorro");
        Servico servico = new Servico(10, "Tosa", 50);

        boolean pode = service.petPodeRealizarServico(pet, servico);

        assertFalse(pode);
    }
}
