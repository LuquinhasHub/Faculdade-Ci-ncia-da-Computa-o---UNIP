package com.mycompany.ex01;
public class Main {

    public static void main(String[] args) {

        // 1. Cria uma instância do objeto de acesso a dados (DAO).
        // A classe PessoaDAO é a ponte entre o seu código Java e o banco de dados.
        PessoaDAO pessoaDAO = new PessoaDAO();
        
        Tela tela = new Tela();
        tela.setVisible(true);
       
        System.out.println("Tentando inserir uma nova pessoa no banco...");
        //pessoaDAO.inserir(novaPessoa);

        System.out.println("Processo finalizado. Verifique seu banco de dados.");

    }
}