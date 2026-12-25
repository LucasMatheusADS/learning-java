package projetos.estoque.teste;

import projetos.estoque.dominio.Produto;

public class EstoqueApp {
  public static void main(String[] args) {
    Produto produto01 = new Produto();
    Produto produto02 = new Produto();

    produto01.nome = "Teclado";
    produto01.preco = 150;
    produto01.quantidade = 20;

    produto02.nome = "Mouse";
    produto02.preco = 100;
    produto02.quantidade = 15;

    produto01.mostrarFicha();
    produto02.mostrarFicha();

  }
}
