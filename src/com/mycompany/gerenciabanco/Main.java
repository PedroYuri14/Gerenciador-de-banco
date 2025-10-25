package com.mycompany.gerenciabanco;

import java.util.Scanner;


class Cliente {

    private String nome;
    private String sobrenome;
    private String cpf;
    private double saldo;

    public Cliente(String nome, String sobrenome, String cpf) {

        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
        this.saldo = 0.0;

    }


    public void Consultarsaldo() {

        System.out.println("seu saldo atualmente é R$" + saldo);

    }

    public void Depositar(double valor) {

        if (valor > 0) {
            saldo += valor;
            System.out.println("Deposito de R$" + valor + "realizado com sucesso");
        }
        else {
            System.out.println("Valor de depósito invalido");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo){
            saldo -= valor;
            System.out.println("Saque de R$" + valor + "realizado com sucesso");
        }
        else {
            System.out.println("Saldo insuficiente ou valor inválido");
        }

    }
}

