package com.petshop2.petshop.model;

public class Pet {
    private String nome;
    private int idade;
    private String tipo;

    public Pet(String nome, int idade, String tipo){
        if(idade<0) throw new IllegalArgumentException("Idade não pode ser negativa");
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
    }
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public int getIdadeEmMeses(){
        return idade*12;
    }


    public String getTipo() {
        return tipo;
    }


}

