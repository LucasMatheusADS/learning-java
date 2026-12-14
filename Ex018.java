public class Ex018 {
  public static void main(String[] args) {
    String[] jogosFavoritos = {"gta","rd2","tlo","rde","hk"};
    for (String jogo : jogosFavoritos) {
      System.out.println(jogo);
    }
    for (int i = 0; i < jogosFavoritos.length; i++) {
      System.out.println(i + 1 + " Colocado: "+ jogosFavoritos[i]);
    }
  }
}