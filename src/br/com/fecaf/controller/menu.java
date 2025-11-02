package br.com.fecaf.controller;

import br.com.fecaf.model.cliente;
import br.com.fecaf.model.conta;
import java.util.Scanner;

public class menu {


    Scanner scanner = new Scanner(System.in);
    cliente referenciaCliente = new cliente();
    conta referenciaConta = new conta();
    login login = new login();

    public void executarMenu() {
        boolean exit = false;

        while (!exit) {

            conta contaCliente = new conta();

            System.out.println("-----------------------------");
            System.out.println("|        BANCO FECAF        |");
            System.out.println("|  O SEU DINHEIRO ESTA AQUI |");
            System.out.println("-----------------------------");
            System.out.println("1. LOGIN                     ");
            System.out.println("2. CRIAR CONTA               ");
            System.out.println("3. EXIT"                      );
            System.out.println("-----------------------------");

            int optionUser = scanner.nextInt();
            scanner.nextLine();

            switch (optionUser) {
                case 1:
                    contaCliente = login.realizarLogin(referenciaConta, referenciaCliente);

                    if (contaCliente != null) {
                        contaCliente.exibirPerfil(contaCliente);
                        acessarConta(contaCliente);
                    }
                    break;

                case 2:
                    referenciaConta.criarConta(referenciaCliente);
                    break;

                case 3:
                    exit = true;
                    break;
            }

        }
    }

    public void acessarConta(conta conta) {
        boolean continuarMenu = true;

        while (continuarMenu) {
            System.out.println("************ MENU ************");
            System.out.println("1. CONSULTAR SALDO            ");
            System.out.println("2. REALIZAR SAQUE             ");
            System.out.println("3. REALIZAR DEPOSITO          ");
            System.out.println("4. REALIZAR TRANSFERENCIA     ");
            System.out.println("5. ENCERRAR SESSÃO            ");
            System.out.println("******************************");

            int optionUser = scanner.nextInt();
            scanner.nextLine();

            switch (optionUser) {
                case 1:
                    conta.consultarSaldo();
                    break;

                case 2:
                    System.out.print("Informe o valor que deseja sacar: ");
                    double valorsaque = scanner.nextDouble();
                    scanner.nextLine();

                    conta.realizarSaque(valorsaque);
                    break;

                case 3:
                    System.out.print("Informe o valor que deseja depositar: ");
                    double valordeposito = scanner.nextDouble();
                    scanner.nextLine();
                    conta.realizarDeposito(valordeposito);
                    break;

                case 4:
                    referenciaConta.transferir(referenciaCliente, conta);
                    break;

                case 5:
                    continuarMenu = false;
                    break;
            }
        }
    }

}
