package com.petshop2.petshop.servico;

public class Servico {
    private int id;
    private String nome;
    private double preco;

    public Servico(int id, String nome, double preco) {
        if (preco < 0) throw new IllegalArgumentException("Preço inválido");
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public int getId(){return id;}
    public String getNome(){return nome;}
    public double getPreco(){ return preco; }
}
