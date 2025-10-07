package br.com.alura.screenmatch.Pratica.desafio5;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) {

        ArrayList<forma> formas = new ArrayList<>();
        formas.add(new Circulo(5));
        formas.add(new Quadrado(4));
        formas.add(new Circulo(2.5));
        formas.add(new Quadrado(10));

        for (forma f : formas){
            System.out.println("Area de " + f.toString() + f.calcularArea() );
        }

    }
}
