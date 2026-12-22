package poo.teste;

import poo.dominio.Carro;

public class CarroTeste {
  public static void main(String[] args) {
    Carro carro1 = new Carro();
    Carro carro2 = new Carro();

    carro1.marca = "Toyota";
    carro1.modelo = "Corolla";
    carro1.ano = 2022;
    carro1.cor = "Prata";

    carro2.marca = "Volkswagen";
    carro2.modelo = "Gol";
    carro2.ano = 2015;
    carro2.cor = "Vermelho";

    carro1.mostrarFicha();

    System.out.println("---------");

    carro2.mostrarFicha();

  }
}