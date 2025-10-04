package com.mycompany.ex01;

public class Carro  {
    private String placa;    // PK do banco
    private String modelo;
    private int ano;
    private String cor;
    private Pessoa dono;     // relação: cada carro tem 0 ou 1 Pessoa

    // Construtor vazio
    public Carro() {}

    // Construtor completo
    public Carro(String placa, String modelo, int ano, String cor, Pessoa dono) {
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.dono = dono;
    }

    // Construtor sem dono (útil quando não tem pessoa associada)
    public Carro(String placa, String modelo, int ano, String cor) {
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
    }

    // Getters e Setters
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    public Pessoa getDono() {
        return dono;
    }
    public void setDono(Pessoa dono) {
        this.dono = dono;
    }

    
    }

