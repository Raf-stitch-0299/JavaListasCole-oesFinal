package br.com.alura.screenmatch.Pratica.desafio6;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) {

        ArrayList<ContaBancaria> contas = new ArrayList<>();
        contas.add(new ContaBancaria("0001",330.99));
        contas.add(new ContaBancaria("0002",3667.00));
        contas.add(new ContaBancaria("0003",6630.83));
        contas.add(new ContaBancaria("0004",1320.12));
        contas.add(new ContaBancaria("0005",30.80));



        // Encontrando a conta com maior saldo
        ContaBancaria maiorSaldo = contas.get(0);
        for (ContaBancaria conta : contas){
            if (conta.getSaldo() > maiorSaldo.getSaldo()){
                maiorSaldo = conta;
            }
        }

        System.out.println("Conta com maior saldo");
        System.out.println(maiorSaldo);
    }
}
