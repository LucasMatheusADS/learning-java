package projetos.estoque.teste;

import projetos.estoque.dominio.Estoque;
import projetos.estoque.dominio.Produto;

public class EstoqueApp {
  public static void main(String[] args) {
    Estoque estoque = new Estoque();
    Produto produto01 = new Produto();
    Produto produto02 = new Produto();
    

    produto01.nome = "Teclado";
    produto01.preco = -33;
    produto01.quantidade = 50;

    produto02.nome = "Mouse";
    produto02.preco = 199;
    produto02.quantidade = 25;

    estoque.listar();
    
    Produto[] produtosParaCadastrar = {produto01, produto02};

    for (Produto produto : produtosParaCadastrar) {
      if(estoque.cadastrar(produto)){
        System.out.println("------------------------------------");
        System.out.println(produto.nome + " produto cadastrado");
        System.out.println("------------------------------------");
      }else{
        System.out.println("------------------------------------");
        System.out.println(produto.nome + " nao Cadastrado");
        System.out.println("------------------------------------");
      }
    }
    estoque.listar();
  }
}
