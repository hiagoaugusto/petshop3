package com.petshop2.petshop;

import org.junit.jupiter.api.Test;

import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.servico.AtendimentoService;
import com.petshop2.petshop.servico.ServicoPet;
import com.petshop2.petshop.model.Pet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class TesteAtendimentoListaVazia {
    @Test
    void ParaServicosVazio() {

        AtendimentoService service = new AtendimentoService();

        Pet pet = new Pet("Luna", 3, "Gato");

        var atendimento = service.realizarAtendimento(pet);

        assertNotNull(atendimento.getServicos());
        assertFalse(atendimento.getServicos().isEmpty(), "A lista de serviços está vazia! Alguém apagou!");
    }
}
