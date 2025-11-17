package com.petshop2.petshop.model;

import java.util.List;
public class Atendimento {
    private Pet pet;
    private List<Servico> servicos;
    private double valorTotal;

    public Atendimento(Pet pet, List<Servico> servicos){
        if(pet == null) throw new IllegalArgumentException("Pet não pode ser null");
        if(servicos == null || servicos.isEmpty()) throw new IllegalArgumentException("Lista de serviços nao pode ser vazia");

        this.pet = pet;
        this.servicos = servicos;
        this.valorTotal = servicos.stream().mapToDouble(Servico::getPreco).sum();
    }

    public Pet getPet(){
        return pet;
    }
    public List<Servico> getServicos(){
        return servicos;
    }

    public double getValorTotal(){
        return valorTotal;
    }
}
