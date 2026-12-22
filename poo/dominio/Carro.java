package poo.dominio;

public class Carro {
  public String marca;
  public String modelo;
  public int ano;
  public String cor;

  public void mostrarFicha(){
  System.out.println("Marca: " + marca);
  System.out.println("Modelo: "+ modelo);
  System.out.println("Ano: "+ ano);
  System.out.println("Cor: "+ cor);
}
}