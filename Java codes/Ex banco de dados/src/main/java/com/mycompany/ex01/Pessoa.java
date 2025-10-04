package com.mycompany.ex01;

   public class Pessoa {
    private String cpf;    // corresponde à coluna CPF
    private String nome;   // corresponde à coluna Nome

    // Construtor vazio (necessário em frameworks e JDBC)
    public Pessoa() {}

    // Construtor completo
    public Pessoa(int id, String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    // Construtor sem id (útil quando o id é gerado pelo banco)
    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    // Getters e Setters
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    // toString para exibir facilmente o objeto
    @Override
    public String toString() {
        return "Pessoa [cpf=" + cpf + ", nome=" + nome + "]";
    }
}
