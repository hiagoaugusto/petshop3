package com.petshop2.petshop.servico;

import com.petshop2.petshop.model.Atendimento;
import com.petshop2.petshop.model.Pet;
import com.petshop2.petshop.model.Servico;

import java.util.List;

public class AtendimentoService {

    public Atendimento realizarAtendimento(Pet pet) {
        List<Servico> servicos = List.of(
                new Servico(1,"Banho", 30.0),
                new Servico(2,"Tosa", 40.0)
        );

        return new Atendimento(pet, servicos);
    }

    public boolean petPodeRealizarServico(Pet pet, Servico servico) {
        if (pet.getIdade() < 0) return false;

        if (pet.getIdadeEmMeses() <= 12 && servico.getNome().equalsIgnoreCase("tosa")) {
            return false;
        }
        return true;
    }

    public double calcularTotal(List<Servico> servicos) {
        return servicos.stream()
                .mapToDouble(Servico::getPreco)
                .sum();
    }
}