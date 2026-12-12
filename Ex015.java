public class Ex015 {
  public static void main(String[] args) {
    double primeiroNumero = 10;
    double segundoNumero = 5;
    char operador = '*';
    double resultado = 0;
    boolean calculoValido = true;
    switch (operador) {
      case '+':
        resultado = primeiroNumero + segundoNumero;
        break;
      case '-':
        resultado = primeiroNumero - segundoNumero;
        break;
      case '*':
        resultado = primeiroNumero * segundoNumero;
        break;
      case '/':
        if(segundoNumero == 0){
          System.out.println("Erro, nao e possivel dividir por 0, escolha outro numero");
          calculoValido = false;
        }else{
          resultado = primeiroNumero / segundoNumero;
        }
        break;
      default:
        System.out.println("Operador Invalido");
        calculoValido = false;
        break;
      
    }
    if(calculoValido){
      System.out.println("O resultado da operacao "+ primeiroNumero + operador + segundoNumero +" = "+ resultado);
    }
  }
}