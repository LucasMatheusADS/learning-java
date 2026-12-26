package projetos.estoque.dominio;

public class Produto {
  public String nome;
  public double preco;
  public int quantidade;
  
  public void mostrarFicha(){
    System.out.println("Nome: " + this.nome);
    System.out.println("Preco: " + this.preco);
    System.out.println("Quantidade: " + this.quantidade);
    System.out.println("---------------------------------------");

  }
  }