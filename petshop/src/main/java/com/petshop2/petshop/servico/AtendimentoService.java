package com.petshop2.petshop.servico;

import com.petshop.petshop1.model.Atendimento;
import com.petshop.petshop1.model.Pet;
import com.petshop.petshop1.model.Servico;

import java.util.List;

public class AtendimentoService {

    public Atendimento realizarAtendimento(Pet pet, List<Servico> servicos) {

        return new Atendimento(pet, servicos);
    }

    public boolean petPodeRealizarServico(Pet pet, Servico servico) {
        if (pet.getIdade() < 0) return false;

        if (pet.getIdade() < 1 && servico.getNome().equalsIgnoreCase("tosa")) {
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