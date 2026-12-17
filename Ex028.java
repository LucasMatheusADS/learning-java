public class Ex028 {
  public static void main(String[] args) {
    int [][] matriz = {{3, 17, 8}, {12, 5, 21}, {9, 14, 2}};
    int somaDaLinha = 0;
    for (int i = 0; i < matriz.length; i++) {
      for (int j = 0; j < matriz[i].length; j++) {
        somaDaLinha += matriz[i][j];
      }
      System.out.println("Linha: "+ i+ " Soma: "+somaDaLinha);
      somaDaLinha = 0;
    }
  }
}
