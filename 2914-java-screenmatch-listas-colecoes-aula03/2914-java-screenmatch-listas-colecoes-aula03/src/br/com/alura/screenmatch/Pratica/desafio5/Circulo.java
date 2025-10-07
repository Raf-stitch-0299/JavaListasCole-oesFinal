package br.com.alura.screenmatch.Pratica.desafio5;

public class Circulo implements forma {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public String toString() {
        return "Círculo (raio = " + raio + ")";
    }

}
