package com.petshop2.petshop;

import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.model.Pet;
import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.servico.AtendimentoService;
import com.petshop2.petshop.servico.ServicoPet;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrecoInvalido {
    @Test
    void deveLancarExcecaoParaPrecoNegativo() {
        AtendimentoService service = new AtendimentoService();
        Pet pet = new Pet("Rex", 3, "Cachorro");

        var atendimento = service.realizarAtendimento(pet);
        var servicos = atendimento.getServicos();

        servicos.forEach( s -> assertTrue(s.getPreco()>=0, "Preço inválido"+ s.getNome()));
    }
}
