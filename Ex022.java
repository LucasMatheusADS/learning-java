public class Ex022 {
  public static void main(String[] args) {
    int[] numeros = {4, 7, 10, 13, 16, 21, 22};
    int quantidadeDePares = 0;
    for (int numero : numeros) {
      if(numero % 2 == 0){
        System.out.println("Par Encontrado: "+ numero);
        quantidadeDePares ++;
      }
    }
    System.out.println("Quantidade de pares encontrados: "+ quantidadeDePares);
  }
}