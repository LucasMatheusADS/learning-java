package poo.dominio;

public class Personagem {
  public String nome;
  public String classe;
  public int nivel;
  public int vida;
  public int forca;

  public void mostrarFicha(){
    System.out.println("Nome: " + nome);
    System.out.println("Classe: " + classe);
    System.out.println("Nivel: " + nivel);
    System.out.println("Vida: " + vida);
    System.out.println("Forca: " + forca);
  }
  public void receberDano(int dano){
    vida -= dano;
    if(vida < 0){
      vida = 0;
    }
    System.out.println("Dano Levado: "+ dano);
    System.out.println("Vida: "+ vida);
  }

  public boolean estaVivo(){
    if(vida <= 0){
      return false;
    }else{
      return true;
    }
  }
}