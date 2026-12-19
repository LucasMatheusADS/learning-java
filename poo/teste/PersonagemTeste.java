package poo.teste;

import poo.dominio.Personagem;

public class PersonagemTeste {
  public static void main(String[] args) {
    Personagem ted = new Personagem();
    Personagem merlin = new Personagem();
    Personagem robin = new Personagem();

    ted.nome = "Ted";
    ted.classe = "Guerreiro";
    ted.nivel = 10;
    ted.vida = 150;
    ted.forca = 25;

    merlin.nome = "Merlin";
    merlin.classe = "Mago";
    merlin.nivel = 12;
    merlin.vida = 80;
    merlin.forca = 8;

    robin.nome = "Robin";
    robin.classe = "Arqueiro";
    robin.nivel = 8;
    robin.vida = 100;
    robin.forca = 15;

    System.out.println("Personagem: 1 ");
    System.out.println("Nome: " + ted.nome);
    System.out.println("Classe: "+ ted.classe);
    System.out.println("Nivel: "+ ted.nivel);
    System.out.println("Vida: "+ ted.vida);
    System.out.println("Forca: "+ ted.forca);

    System.out.println("----------------------");

    System.out.println("Personagem: 2 ");
    System.out.println("Nome: "+ merlin.nome);
    System.out.println("Classe: "+merlin.classe);
    System.out.println("Nivel: "+merlin.nivel);
    System.out.println("Vida: "+merlin.vida);
    System.out.println("Forca: "+merlin.forca);

    System.out.println("----------------------");

    System.out.println("Personagem: 3 ");
    System.out.println("Nome: "+robin.nome);
    System.out.println("Classe: "+robin.classe);
    System.out.println("Nivel: "+robin.nivel);
    System.out.println("Vida: "+robin.vida);
    System.out.println("Forca: "+robin.forca);
  }
}