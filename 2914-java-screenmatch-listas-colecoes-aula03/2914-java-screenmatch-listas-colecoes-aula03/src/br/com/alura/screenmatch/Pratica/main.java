package br.com.alura.screenmatch.Pratica;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("livro");
        list.add("manga");
        list.add("quadrinhos");

        for (String livros : list){
            System.out.println(livros);
        }

    }
}
