package poo.teste;

import poo.dominio.Personagem;

public class PersonagemTeste {
  public static void main(String[] args) {
    Personagem ted = new Personagem();
    Personagem merlin = new Personagem();
    Personagem robin = new Personagem();
    Personagem lucas = new Personagem();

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

    lucas.nome = "Lucas";
    lucas.classe = "Bandido";
    lucas.nivel = 20;
    lucas.vida = 50;
    lucas.forca = 15;

    ted.mostrarFicha();

    System.out.println("----------------------");

    merlin.mostrarFicha();

    System.out.println("----------------------");

    robin.mostrarFicha();

    System.out.println("----------------------");

    lucas.mostrarFicha();
    lucas.receberDano(30);
    if(lucas.estaVivo()){
      System.out.println("Esta vivo");
    }else{
      System.out.println("Esta morto");
    }
  }
}