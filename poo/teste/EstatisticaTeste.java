package poo.teste;

import poo.dominio.Estatistica;

public class EstatisticaTeste {
  public static void main(String[] args) {
    Estatistica estatistica = new Estatistica();
    double[] notas = {7.5, 8, 6, 9.5, 10};
    double resultado = estatistica.media(notas);
    System.out.println("Media: " + resultado);
    System.out.println("Maior Numero: " + estatistica.maiorNumero(notas));
    System.out.println("Quantidade de Pares: " + estatistica.quantidadeDePares(notas));
  }
}
