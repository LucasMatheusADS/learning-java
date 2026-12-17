public class Ex029 {
  public static void main(String[] args) {
    int[][] matriz = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
    int somaDaDiagonal = 0;
    for (int i = 0; i < matriz.length; i++) {
      for (int j = 0; j < matriz[i].length; j++) {
        if (i == j) {
          somaDaDiagonal += matriz[i][j];
          System.out.print(matriz[i][j] + " ");
        }
      }
    }
    System.out.println("\nO resultado da soma da Diagonal: " + somaDaDiagonal);
  }
}