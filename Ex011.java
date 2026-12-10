public class Ex011 {
  public static void main(String[] args) {
    double salario = 1250;
    double aumentoBaixo = 0.10;
    double aumentoAlto= 0.15;
    double limiteSalarial = 1250;
    double calculo;
    double salarioComAumento;
    if(salario > limiteSalarial){
      calculo = salario * aumentoBaixo;
    }else{
      calculo = salario * aumentoAlto;
    }
    salarioComAumento = salario + calculo;
    System.out.println("O seu salario de "+salario+"ganhou um aumento e ficou "+ salarioComAumento);
  }
}