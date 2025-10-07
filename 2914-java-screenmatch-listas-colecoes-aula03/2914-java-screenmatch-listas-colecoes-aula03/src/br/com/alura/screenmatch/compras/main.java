package br.com.alura.screenmatch.compras;

import java.util.Collections;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite o quanto de dinheiro vc tem pobre: ");
        double limite = leitura.nextDouble();
        Cartao cartao = new Cartao(limite);

        int sair = 1;
        while (sair != 0) {
            System.out.println("ta, me diz a procima coisa inutil que quer comprar");
            String descricao = leitura.next();

            System.out.println("Digita quanto custa que vou pensar no teu caso");
            double valor = leitura.nextDouble();

            Compra compra = new Compra(descricao, valor);
            boolean compraRealizada = cartao.lancaCompra(compra);

            if (compraRealizada) {
                System.out.println("tá, deixa q eu banco vc bb");
                System.out.println("agora 0 para dar o fora daqui ou 1 para tentar me convencer pra comprar mais algo");
                sair = leitura.nextInt();
            } else {
                System.out.println("Há vai sonhando, some daqui!");
                sair = 0;
            }

        }

        System.out.println("************");
        System.out.println("COMPRAS QUE EU POR PURA BONDADE REALIZEI:\n");

        Collections.sort(cartao.getCompras());

        for (Compra c : cartao.getCompras()) {
            System.out.println(c.getDescricao() + " - " + c.getValor());
        }
        System.out.println("\n ************* ");

        System.out.println("\n Saldo do cartão: " +cartao.getSaldo());

    }
}
