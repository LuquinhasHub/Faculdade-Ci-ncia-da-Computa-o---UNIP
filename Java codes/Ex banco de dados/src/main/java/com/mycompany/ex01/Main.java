package com.mycompany.ex01;

public class Main {

    public static void main(String[] args) {

        // 1. Cria uma instância do objeto de acesso a dados (DAO).
        // A classe PessoaDAO é a ponte entre o seu código Java e o banco de dados.
        PessoaDAO pessoaDAO = new PessoaDAO();
        
        Tela tela = new Tela();
        tela.setVisible(true);
        // 2. Cria um novo objeto Pessoa com os dados que você quer salvar.
        // O ID não é necessário aqui, pois ele será gerado automaticamente pelo banco de dados.
        //Pessoa novaPessoa = new Pessoa("Julia", "12345678900");

        // 3. Chama o método 'inserir' do DAO para salvar a pessoa no banco.
        // Todo o trabalho de escrever a instrução SQL é feito dentro do DAO,
        // então aqui no Main, a chamada é simples e direta.
        System.out.println("Tentando inserir uma nova pessoa no banco...");
        //pessoaDAO.inserir(novaPessoa);

        System.out.println("Processo finalizado. Verifique seu banco de dados.");

    }
}