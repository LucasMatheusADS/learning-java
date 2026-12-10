public class Ex004 {
  public static void main(String[] args) {
    double produto = 5000;
    double salario = 10000;
    double valorDoAumento = 15 / 100d;
    double valorDoDesconto = 5 / 100d;
    double aumento = salario * valorDoAumento;
    double desconto = produto * valorDoDesconto;
    double salarioFinal = salario + aumento;
    double produtoFinal = produto - desconto;

    System.out.println(
        "O salario de " + salario + " Ganhou um aumento de " + valorDoAumento * 100 + "% E ficou " + salarioFinal);
    System.out.println(
        "O produto de " + produto + " Ganhou um desconto de " + valorDoDesconto * 100 + "% E ficou " + produtoFinal);
  }
}