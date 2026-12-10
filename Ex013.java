public class Ex013 {
  public static void main(String[] args) {
    double primeiroNumero = 1;
    double segundoNumero = 9;
    double terceiroNumero = 5;
    double maiorNumero = primeiroNumero;
    double menorNumero = primeiroNumero;
    if(segundoNumero > maiorNumero && segundoNumero > terceiroNumero){
      maiorNumero = segundoNumero;
    }if(terceiroNumero > maiorNumero){
      maiorNumero = terceiroNumero;
    }if(segundoNumero < menorNumero && segundoNumero < terceiroNumero){
      menorNumero = segundoNumero;
    }if(terceiroNumero < menorNumero){
      menorNumero = terceiroNumero;
    }
    System.out.println("O maior numero: "+maiorNumero);
    System.out.println("O menor numero: "+menorNumero);
    }
  
  }

