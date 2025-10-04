package com.mycompany.ex01;

public class Carro  {
    private String placa;    // PK do banco
    private String modelo;
    private int ano;
    private String cor;
    private int IdDono;

    // Construtor vazio
    public Carro() {}

    // Construtor completo
    public Carro(String placa, String modelo, int ano, String cor, int IdDono) {
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.IdDono = IdDono;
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
    public int getIdDono() {
        return IdDono;    
    }
    public void setIdDono(int idDaPessoa){
        this.IdDono = IdDono;
    }
    }

