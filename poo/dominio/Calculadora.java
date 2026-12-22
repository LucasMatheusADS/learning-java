package poo.dominio;

public class Calculadora {
  public double somar(double num1, double num2) {
    return num1 + num2;
  }

  public double subtrair(double num1, double num2) {
    return num1 - num2;
  }

  public double multiplicar(double num1, double num2) {
    return num1 * num2;
  }

  public double dividir(double num1, double num2) {
    if (num2 == 0) {
      System.out.println("Nao e possivel dividir por 0");
      return Double.NaN;
    }
    return num1 / num2;
  }
}