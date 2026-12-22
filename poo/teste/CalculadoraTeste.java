package poo.teste;

import poo.dominio.Calculadora;

public class CalculadoraTeste {
  public static void main(String[] args) {
    Calculadora calculadora = new Calculadora();

    double resultadoSoma = calculadora.somar(10, 5);
    double resultadoSubtrair = calculadora.subtrair(10, 5);
    double resultadoMultiplicar = calculadora.multiplicar(10, 5);
    double resultadoDividir = calculadora.dividir(10, 5);

    System.out.println("Soma: " + resultadoSoma);

    System.out.println("Subtracao: " + resultadoSubtrair);

    System.out.println("Multiplicacao: " + resultadoMultiplicar);

    System.out.println("Divisao: " + resultadoDividir);
  }
}