package projetos.batalharpg.teste;

import projetos.batalharpg.dominio.Heroi;
import projetos.batalharpg.dominio.Monstro;

public class Batalhateste {
  public static void main(String[] args) {

    Monstro chefao = new Monstro();
    Heroi[] grupo = new Heroi[3];
    grupo[0] = new Heroi();
    grupo[1] = new Heroi();
    grupo[2] = new Heroi();

    grupo[0].nome = "Ted";
    grupo[0].classe = "Guerreiro";
    grupo[0].vida = 120;
    grupo[0].ataque = 18;
    grupo[0].defesa = 10;

    grupo[1].nome = "Merlin";
    grupo[1].classe = "Mago";
    grupo[1].vida = 70;
    grupo[1].ataque = 30;
    grupo[1].defesa = 3;

    grupo[2].nome = "Robin";
    grupo[2].classe = "Arqueiro";
    grupo[2].vida = 90;
    grupo[2].ataque = 22;
    grupo[2].defesa = 6;

    chefao.nome = "Dragao";
    chefao.vida = 300;
    chefao.ataque = 25;
    chefao.defesa = 8;

    int turno = 0;
    int danoCausadoHeroi = 0;
    int danoCausadoDoChefao = 0;

    while (chefao.vida > 0 && (grupo[0].vida > 0 || grupo[1].vida > 0 || grupo[2].vida > 0)) {
      if (turno % 2 == 0) {
        for (Heroi heroi : grupo) {
          if (heroi.vida > 0 && chefao.vida > 0) {
            danoCausadoHeroi = heroi.ataque - chefao.defesa;
            chefao.vida -= danoCausadoHeroi;
            if (chefao.vida < 0) {
              chefao.vida = 0;
            }
            System.out.println(heroi.nome + " Atacou o " + chefao.nome);
            System.out.println("Dano Causado: " + danoCausadoHeroi);
            System.out.println("Vida do Chefao: " + chefao.vida);
            System.out.println("------------------------------------------");
          }
        }
      } else {
        for (Heroi heroi : grupo) {
          if (heroi.vida > 0) {
            danoCausadoDoChefao = chefao.ataque - heroi.defesa;
            heroi.vida -= danoCausadoDoChefao;
            if (heroi.vida < 0) {
              heroi.vida = 0;
            }

            System.out.println(chefao.nome + " Atacou " + heroi.nome);
            System.out.println("Dano Causado: " + danoCausadoDoChefao);
            System.out.println("Vida do " + heroi.nome + ": " + heroi.vida);
            System.out.println("------------------------------------------");
            break;
          }
        }
      }
      turno += 1;
    }
    if (chefao.vida == 0) {
      System.out.println("Os Herois ganharam");
    } else {
      System.out.println("O Chefao Ganhou");
    }
    int rodadas = (turno + 1) / 2;
    System.out.println("A Batalha Durou: " + rodadas + " Rodadas");
  }
}