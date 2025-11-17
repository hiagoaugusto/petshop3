package com.petshop2.petshop;

import com.petshop2.petshop.servico.AtendimentoService;
import org.junit.jupiter.api.Test;

import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.model.Pet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class TesteCalculoTotalAtendimentos {
    @Test
    void deveCalcularTotalDosServicos() {
        AtendimentoService service = new AtendimentoService();

        List<Servico> servicos = List.of(
                new Servico(1, "Banho", 30),
                new Servico(2, "Vacina", 70)
        );

        double total = service.calcularTotal(servicos);

        assertEquals(100.0, total);
    }
}
