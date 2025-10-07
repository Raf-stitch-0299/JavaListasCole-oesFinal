package br.com.alura.screenmatch.Pratica.desafio5;

public class Quadrado implements forma{
    private double lado;

    public Quadrado(double lado){
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public String toString(){
        return "Quando (lado = " + lado + ")";
    }

}
