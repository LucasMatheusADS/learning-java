public class Ex023 {
  public static void main(String[] args) {
    String[] nomes = { "Lucas", "Matheus", "Jorge" };
    String nomeProcurado = "Matheus";
    boolean encontrado = false;
    for (int i = 0; i < nomes.length; i++) {
      if (nomeProcurado.equals(nomes[i])) {
        int posicao = i + 1;
        System.out.println("O nome foi encontrado na posicao: " + posicao);
        encontrado = true;
        break;
      }
    }
    if (!encontrado) {
      System.out.println("O nome nao foi encontrado");
    }
  }
}
