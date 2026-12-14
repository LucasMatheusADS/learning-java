public class Ex021 {
  public static void main(String[] args) {
    double[] listaDeNumeros = {23, 7, 45, 12, 3, 38};
    double maiorNumero = listaDeNumeros[0];
    double menorNumero = listaDeNumeros[0];

    for (double numero : listaDeNumeros) {
      if(numero > maiorNumero){
        maiorNumero = numero;
      }else{
        if(numero < menorNumero){
          menorNumero = numero;
        }
      }
    }
    System.out.println("Maior Numero: "+ maiorNumero);
    System.out.println("Menor Numero: "+ menorNumero);
  }
}