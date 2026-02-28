package com.cadastro.sistema.view;

import java.util.Scanner;
import com.cadastro.sistema.service.ClienteService;
import com.cadastro.sistema.model.Cliente;

public class Menu {

    private Scanner sc = new Scanner(System.in);
    private ClienteService service = new ClienteService();

    public void exibir() {
        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Excluir");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> excluir();
            }

        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        service.cadastrar(id, nome, email);
        System.out.println("Cliente cadastrado!");
    }

    private void listar() {
        for (Cliente c : service.listar()) {
            System.out.println(c);
        }
    }

    private void excluir() {
        System.out.print("ID para excluir: ");
        int id = sc.nextInt();

        if (service.excluir(id))
            System.out.println("Removido!");
        else
            System.out.println("Cliente não encontrado.");
    }
}