package br.com.alura.screenmatch.Pratica.desafio4;

import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {

        ArrayList<Produto> produtos = new ArrayList<>();

        Produto produto1 = new Produto("Popy ", 200.00);
        Produto produto2 = new Produto("huggy ", 390.00);
        Produto produto3 = new Produto("long legs ", 540.00);
        Produto produto4 = new Produto("vhs ", 20.40);


        produtos.add(produto1);
        produtos.add(produto2);
        produtos.add(produto3);
        produtos.add(produto4);



        double soma = 0;
        for (Produto p : produtos){
            soma += p.getPreco();
        }
        double media = soma / produtos.size();

        System.out.printf("Preço medio dos produtos ", media);
    }
}
