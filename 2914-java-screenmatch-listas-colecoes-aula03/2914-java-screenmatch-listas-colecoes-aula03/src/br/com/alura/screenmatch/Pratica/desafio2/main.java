package br.com.alura.screenmatch.Pratica.desafio2;

public class main {
    public static void main(String[] args) {

  Animal animal = new Cachorro(); // já é um cachorro, mas e tratado como animal

        if (animal instanceof Cachorro){
            Cachorro scooby = (Cachorro) animal;
            scooby.emitirSom();
            scooby.cor();
        }else {
            System.out.println("isso n e um cachorro");
        }


    }
}
