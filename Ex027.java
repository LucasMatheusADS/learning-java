public class Ex027 {
  public static void main(String[] args) {
    int [][] matriz = {{3, 17, 8}, {12, 5, 21}, {9, 14, 2}};
    int maiorNumero = matriz[0][0];
    int linha = 0;
    int coluna = 0;
    for (int i = 0; i < matriz.length; i++) {
      for (int j = 0; j < matriz[i].length; j++) {
        if(matriz[i][j] > maiorNumero){
          maiorNumero = matriz[i][j];
          linha = i;
          coluna = j;
        }
      }
    }
    System.out.println("Maior numero:"+ maiorNumero +" Linha:"+ linha +" Coluna:"+coluna);
          }
      }