package br.com.alura.screenmatch.exemplo;

import java.lang.reflect.Array;
import java.util.Arrays;

public class teste {
    public static void main(String[] args) {

        int [] numeros = {10,20,30,40};
        System.out.println(numeros [0]); //imprime o 10
        System.out.println(numeros [2]); //imprime o 30




        //e possivel modificar pelo imdice (index)

        int[] outrosNumeros = {50,60,70,80};
        outrosNumeros [1] = 99;  //muda o valor da posição 1 (20) para 99
        System.out.println( outrosNumeros [1]);



        //iteração atraves de arrays (loops)
        //para percorrer todos os elementos, usamos loops como for ou for-each.

        System.out.println("\ncomessa no 0 (90), percorre o arrey enquanto" +
                "S i for menor que o tamanho da lista, vai pro proximo index");
        int[] maisNumeros = {90,92,93,94};
        for (int i = 0; i < maisNumeros.length; i++){
            System.out.println(maisNumeros[i]);

        }



        //for each
        System.out.println("\n faz o mesmo s q mais simples kk");
        for (int n : maisNumeros){
            System.out.println(n);

        }





        int[] aindaMaisNumeros = {40,70,33,99};
        //metodos uteis da classe Arrays (sort,binarySearch,fill,equals)
        //Arreys.sort (arrey) Ordena o arrey em ordem crescente
        Arrays.sort(numeros);
        System.out.println(Arrays.toString(aindaMaisNumeros));

        int pos = Arrays.binarySearch(aindaMaisNumeros, 70);
        System.out.println("posição do 70 " + pos);

        Arrays.fill(aindaMaisNumeros, 5);
        System.out.println(Arrays.toString(aindaMaisNumeros));

        int[] a = {1,2,3};
        int[] b = {1,2,3};
        System.out.println(Arrays.equals(a,b)); //true







    }
}
