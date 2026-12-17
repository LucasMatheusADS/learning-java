public class Ex026 {
  public static void main(String[] args) {
    int[][] matriz = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
    double somaTotalDosNumeros = 0;
    int quantidadeDeNmrNaMatriz = 0;
    for (int[] linha : matriz) {
      for (int num : linha) {
        somaTotalDosNumeros += num;
        quantidadeDeNmrNaMatriz += 1;
        System.out.print(num + " ");
      }
      System.out.println();
    }
    System.out.println(somaTotalDosNumeros);
    System.out.println("Media: " + somaTotalDosNumeros / quantidadeDeNmrNaMatriz);
  }
}