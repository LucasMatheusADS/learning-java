package poo.teste;

import poo.dominio.Personagem;

public class ReferenciaTeste {
  public static void main(String[] args) {
    Personagem heroi = new Personagem();
    Personagem outro = new Personagem();
    heroi.nome = "Arthur";
    Personagem copia = heroi;
    copia.nome = "Merlin";
    outro.nome = "Robin";
    // Ira sair Merlin por causa que nao foi criado outro objeto, apenas inteligou copia com heroi entao os 2 vamo sair merlin

    System.out.println(heroi.nome);
    System.out.println(copia.nome);
    System.out.println(outro.nome);
  }
}
