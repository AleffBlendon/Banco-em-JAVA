package br.com.fecaf.controller;

import br.com.fecaf.model.cliente;
import br.com.fecaf.model.conta;
import java.util.Scanner;

public class login {

    Scanner scanner = new Scanner(System.in);

    public conta realizarLogin (conta referenciaConta, cliente referenciaCliente) {
        System.out.print("informe o CPF: ");
        long cpfUser = scanner.nextLong();
        scanner.nextLine();
        System.out.println("Informe a Senha: ");
        String passwordUser = scanner.nextLine();

        conta contaCliente = validarLogin(cpfUser, passwordUser, referenciaConta,referenciaCliente);

        if (contaCliente != null) {
            return contaCliente;
        } else {
            System.out.println("Dados incorretos ! Verifique novamente ou abra uma conta");
        }
        return null;


    }

    public conta validarLogin (long cpfUser, String passwordUser,conta referenciaConta,cliente referenciaCliente) {
        cliente dadosCliente = referenciaCliente.pesquisarCliente(cpfUser);

        if (dadosCliente != null) {
            conta contaCliente = referenciaConta.pesquisarConta(dadosCliente);
            String password = contaCliente.getPassword();

            if (password.equals(passwordUser)) {
                return contaCliente;
            }
        }
        return null;

    }

}
