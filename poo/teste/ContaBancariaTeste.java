package poo.teste;

import poo.dominio.ContaBancaria;

public class ContaBancariaTeste {
  public static void main(String[] args) {
    ContaBancaria contaBancaria = new ContaBancaria();

    contaBancaria.titular = "Lucas";
    contaBancaria.saldo = 2000;

    contaBancaria.mostrarSaldo();

    contaBancaria.depositar(4000);

    boolean saqueConfirmado = contaBancaria.sacar(500);


    if(saqueConfirmado){
      System.out.println("Saque Confirmado");
    }else{
      System.out.println("Saque Negado");
    }
  }
}