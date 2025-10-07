package org.example;

public class Main {
    public static void main(String[] args) {

        Calculadora calculadora = new Calculadora();

        double a = 20;
        double b = 10;

        System.out.println("Soma: " + calculadora.somar(a, b));
        System.out.println("Subtração: " + calculadora.subtrair(a, b));
        System.out.println("Divisão: " + calculadora.dividir(a, b));
    }
}
