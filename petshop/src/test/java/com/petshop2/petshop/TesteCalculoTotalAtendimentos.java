package com.petshop2.petshop;

import com.petshop2.petshop.servico.AtendimentoService;
import org.junit.jupiter.api.Test;

import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.model.Pet;
import com.petshop2.petshop.servico.AtendimentoService;
import com.petshop2.petshop.servico.ServicoPet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class TesteCalculoTotalAtendimentos {
    @Test
    void deveCalcularTotalDosServicos() {
        AtendimentoService service = new AtendimentoService();

        ServicoPet servicoPet = new ServicoPet();
        Pet pet = servicoPet.listarPets().get(0);

        var atendimento = service.realizarAtendimento(pet);

        List<Servico> servicosDoSistema = atendimento.getServicos();

        double somaEsperada = servicosDoSistema.stream()
                .mapToDouble(Servico::getPreco)
                .sum();

        double totalCalculado = service.calcularTotal(servicosDoSistema);

        assertEquals(somaEsperada, totalCalculado,
                "Total calculado deve ser igual à soma dos preços dos serviços reais do sistema");
    }
    }
