package br.com.fecaf.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class cliente {

    // encapsulamento
    private String nome;
    private long cpf, rg, telefone;

    // instanciar scanner
    Scanner scanner = new Scanner(System.in);

    // list
    List<cliente> listClientes = new ArrayList<>();

    public long cadastrarCliente () {
        System.out.println("/------------- Cadastro de Cliente -------------/");
        System.out.print("Informe o nome: ");
        nome = scanner.nextLine();
        System.out.print("Informe o cpf: ");
        cpf = scanner.nextLong();
        System.out.print("Informe o RG: ");
        rg = scanner.nextLong();
        System.out.print("Informe o telefone: ");
        telefone = scanner.nextLong();
        scanner.nextLine();
        System.out.println("/------------------------------------------------/");

        return getCpf();


    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public long getCpf() {
        return cpf;
    }

    public void setCpf(long cpf) {
        this.cpf = cpf;
    }

    public long getRg() {
        return rg;
    }

    public void setRg(long rg) {
        this.rg = rg;
    }

    public long getTelefone() {
        return telefone;
    }

    public void setTelefone(long telefone) {
        this.telefone = telefone;
    }

    public void adicionarClientes (cliente cliente) {
        listClientes.add(cliente);
    }

    public void listarClientes () {
        for (cliente cliente : listClientes) {
            System.out.println(cliente.getNome());
            System.out.println(cliente.getCpf());
        }
    }

    public cliente pesquisarCliente (long cpf) {
        for (cliente cliente : listClientes) {
            long cpfCliente = cliente.getCpf();

            if (cpfCliente == cpf) {
                return cliente;
            }

        }
        return null;

    }










}


