package com.petshop2.petshop;


import org.junit.jupiter.api.Test;

import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.servico.ServicoPet;
import com.petshop2.petshop.servico.AtendimentoService;
import com.petshop2.petshop.model.Pet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TesteAtendimentoValido {
    @Test
    void deveCriarAtendimentoComSucesso() {

        ServicoPet servicoPet = new ServicoPet();
        List<Pet> petsExistentes = servicoPet.listarPets();

        Pet pet = petsExistentes.get(0);

        AtendimentoService atendimentoService = new AtendimentoService();
        Atendimento atendimento = atendimentoService.realizarAtendimento(pet);

        List<Servico> servicosDoSistema = atendimento.getServicos();

        double somaEsperada = servicosDoSistema.stream()
                .mapToDouble(Servico::getPreco)
                .sum();


        assertEquals(somaEsperada, atendimento.getValorTotal(),
                "Valor total deve ser a soma real dos serviços da lista");

        assertEquals(servicosDoSistema.size(), atendimento.getServicos().size(),
                "A quantidade de serviços deve ser igual à lista criada pelo sistema");

        assertEquals(pet.getNome(), atendimento.getPet().getNome(),
                "O nome do pet deve ser o mesmo da lista ServicoPet");
    }
    }
