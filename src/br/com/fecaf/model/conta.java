package br.com.fecaf.model;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class conta {

    private int numeroConta;
    private String agencia = "2808-XX";
    String password, confirmPassword;
    private double saldo = 0;
    private cliente cliente;

    List<conta> listContas = new ArrayList<>();

    public void transferir (cliente referenciaCliente, conta contacliente) {

        System.out.println("Informe o CPF do destinatário: ");
        long cpf = scanner.nextLong();
        scanner.nextLine();

        cliente clienteDestinatario = referenciaCliente.pesquisarCliente(cpf);
        conta contadestinatario = pesquisarConta(clienteDestinatario);

        if (contadestinatario != null) {
            System.out.println("| Transferencia para: " + clienteDestinatario.getNome());
            System.out.print("Informe o valor: ");
            double valor = scanner.nextDouble();

            if (contacliente.saldo >= valor) {
                System.out.println("Transferencia realizada com sucesso !!!");
                System.out.println("_______________> Comprovante :");
                System.out.println("Agencia: " + contacliente.getAgencia());
                System.out.println("Conta: " + contacliente.getNumeroConta());
                System.out.println("Remetente: " + contacliente.cliente.getNome());
                System.out.println("CPF do remetente: " + contacliente.cliente.getCpf());
                System.out.println("Valor: " + valor);
                System.out.println("Agencia: " + contadestinatario.getAgencia());
                System.out.println("Conta: " + contadestinatario.getNumeroConta());
                System.out.println("Destinatario: " + contadestinatario.cliente.getNome());
                System.out.println("CPF do destinatario: " + contadestinatario.cliente.getCpf());
                System.out.println("/------------------------------------------------------------/");

                contacliente.saldo -= valor;
                contadestinatario.saldo += valor;

            } else {
                System.out.println("Saldo para transferencia indisponivel");
            }
        } else {
            System.out.println("CPF destinatário não encontrado !");
        }
    }

    Scanner scanner =new Scanner(System.in);

    public void criarConta (cliente referenciaCliente){

        cliente cliente = new cliente();
        long cpfCliente = cliente.cadastrarCliente();

        referenciaCliente.adicionarClientes(cliente);
        conta conta = new conta();

        cliente clienteConta = referenciaCliente.pesquisarCliente(cpfCliente);

        conta.gerarConta(clienteConta);
        adicionarList(conta);
    }



    public void gerarConta(cliente cliente) {
        System.out.println("/--------- Gerando conta ----------/");
        numeroConta = (int) (Math.random()*10000);
        System.out.print("Informe uma senha: ");
        password = scanner.nextLine();

        do {
            System.out.print("Confirme a Senha: ");
            confirmPassword = scanner.nextLine();

            if (!password.equals(confirmPassword)) {
                System.out.println("Senha invalida");
            }

        } while (!password.equals(confirmPassword));

        System.out.println("/----------------------------------/");

        this.cliente = cliente;

    }

    public void realizarSaque (double valor) {
        boolean validaSaque = avaliarSaque(valor);

        if (validaSaque) {
            this.saldo -= valor;

        } else  {
            System.out.println("Saque invalido");
        }

        System.out.println("O saldo disponivel na conta é: " + this.saldo);


    }

    public boolean avaliarSaque(double valor) {
        if (this.saldo >= valor) {
            return true;
        } else  {
            return false;
        }
    }

    public void realizarDeposito (double valor) {
        this.saldo += valor;
        System.out.println("O saldo disponivel na conta é: " + this.saldo);

    }

    public void consultarSaldo () {
        System.out.println("O salto disponivel na conta é " + this.saldo);
    }

    public void adicionarList (conta conta) {
        listContas.add(conta);

    }

    public conta pesquisarConta (cliente cliente) {
        for (conta conta : listContas) {
            if (cliente == conta.cliente) {
                return conta;
            }
        }
        return null;

    }

    public void exibirPerfil (conta conta) {
        System.out.println("/----------------------------/");
        System.out.println("Ola " + conta.cliente.getNome() + " !");
        System.out.println("Agencia: " + conta.getAgencia());
        System.out.println("Conta: " + conta.getNumeroConta());
        System.out.println("/----------------------------/");
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }











}
