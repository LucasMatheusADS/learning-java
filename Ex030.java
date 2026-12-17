public class Ex030 {
  public static void main(String[] args) {
    int[][] matriz = { { 2, 7, 4, 9 }, { 1, 6, 3, 8 }, { 5, 10, 11, 12 } };
    int quantidadeDePares = 0;
    for(int[] linha : matriz){
      for(int numero : linha){
        if(numero % 2 == 0){
          quantidadeDePares++;
        }
      }
    }
    System.out.println("Quantidade de pares: "+quantidadeDePares);
      }
    }