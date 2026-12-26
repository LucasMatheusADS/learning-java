package projetos.estoque.dominio;

public class Estoque {
  public int capacidade = 10;
  int contador = 0;
  Produto[] produtos = new Produto[capacidade];

  public boolean cadastrar(Produto p) {
    if (contador >= capacidade || p.preco < 0 || p.quantidade < 0) {
      return false;
    } else {
      produtos[contador] = p;
      contador++;
      return true;
    }
  }

  public void listar() {
    if (contador > 0) {
      for (int i = 0; i < contador; i++) {
        produtos[i].mostrarFicha();
      }
    } else {
      System.out.println("Estoque vazio");
    }
  }
}