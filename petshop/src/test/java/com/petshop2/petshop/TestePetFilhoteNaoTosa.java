package com.petshop2.petshop;
import com.petshop2.petshop.servico.AtendimentoService;
import org.junit.jupiter.api.Test;
import com.petshop2.petshop.servico.ServicoPet;
import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.model.Servico;
import com.petshop2.petshop.model.Pet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestePetFilhoteNaoTosa {

    @Test
    void filhoteNaoPodeFazerTosa() {
        AtendimentoService atendimentoService = new AtendimentoService();
        ServicoPet servicoPet = new ServicoPet();

        Pet filhote = servicoPet.listarPets()
                .stream()
                .filter(p -> p.getIdadeEmMeses() <= 12)
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Nenhum pet filhote encontrado na lista! Alguém alterou os pets!")
                );

        Atendimento atendimento = atendimentoService.realizarAtendimento(filhote);

        Servico servicoTosa = atendimento.getServicos()
                .stream()
                .filter(s -> s.getNome().equalsIgnoreCase("Tosa"))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Serviço 'Tosa' não está mais cadastrado! Alguém alterou a lista!")
                );


        assertFalse(
                atendimentoService.petPodeRealizarServico(filhote, servicoTosa),
                "ERRO: Filhote conseguiu fazer Tosa! Alguém mudou a idade ou alterou a regra do sistema!"
        );
    }


}
