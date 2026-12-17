public class Ex025 {
  public static void main(String[] args) {
    int[][] matriz = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
    for (int[] linha : matriz) {
      for (int num : linha) {
        System.out.print(num + " ");
      }
      System.out.println();
    }
  }
}