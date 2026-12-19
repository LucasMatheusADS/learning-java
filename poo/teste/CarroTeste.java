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

    System.out.println("Carro1: ");
    System.out.println("Marca: " + carro1.marca);
    System.out.println("Modelo: " + carro1.modelo);
    System.out.println("Ano: " + carro1.ano);
    System.out.println("Cor: " + carro1.cor);

    System.out.println("---------");

    System.out.println("Carro2: ");
    System.out.println("Marca: " + carro2.marca);
    System.out.println("Modelo: " + carro2.modelo);
    System.out.println("Ano: " + carro2.ano);
    System.out.println("Cor: " + carro2.cor);

  }
}