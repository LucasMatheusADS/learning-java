package poo.dominio;

public class Estatistica {
  public double media(double[] numeros){
    double soma = 0;
    for(double numero : numeros){
      soma += numero;
    }
    return soma / numeros.length;
  }

  public double maiorNumero(double[] numeros){
    double maior = numeros[0];
    for(double numero : numeros){
      if(numero > maior){
        maior = numero;
      }
    }
    return maior;
  }

  public int quantidadeDePares(double[] numeros){
    int quantidade = 0;
    for(double numero : numeros){
      if(numero % 2 == 0){
        quantidade ++;
      }
    }
    return quantidade;
  }
}