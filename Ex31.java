public class Ex31 {
  public static void main(String[] args) {
    char[][] tabuleiro = {
        { 'X', 'O', 'X' },
        { 'O', 'X', 'O' },
        { 'O', 'X', 'X' }
    };
    for (char[] mostrar : tabuleiro) {
      for (char letras : mostrar) {
        System.out.print("| " + letras + " |");
      }
      System.out.println("");
    }
    boolean linhaCompleta = false;
    boolean diagonalCompleta = false;
    int linha = 0;

    for (int i = 0; i < tabuleiro.length; i++) {
      for (int j = 0; j < tabuleiro[i].length; j++) {
        if (tabuleiro[i][j] == 'X') {
          if (tabuleiro[i][0] == tabuleiro[i][1] && tabuleiro[i][1] == tabuleiro[i][2]) {
            linhaCompleta = true;
            linha = i + 1;
          }
        }
      }
    }
    if('X' == tabuleiro[0][0] && tabuleiro[0][0] == tabuleiro[1][1] && tabuleiro[1][1] == tabuleiro[2][2]){
      diagonalCompleta = true;
      }
    
    if (linhaCompleta) {
      System.out.println("Linha:" + linha + " Completa");
    }
    if(diagonalCompleta){
      System.out.println("O X completou Uma Diagonal");
    }
    if(!linhaCompleta && !diagonalCompleta){
      System.out.println("O X nao completou nada");
    }
  }
}