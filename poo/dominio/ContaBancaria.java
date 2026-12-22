package poo.dominio;

public class ContaBancaria {
  public String titular;
  public double saldo;

  public void mostrarSaldo(){
    System.out.println("Saldo: " + saldo);
  }

  public void depositar(double valor){
    if(valor > 0){
      saldo += valor;
      System.out.println("Valor do Deposito: " + valor);
      System.out.println("Novo Saldo: "+ saldo);
    }else{
      System.out.println("Nao e possivel realizar esse deposito");
    }

  }

  public boolean sacar(double valor){
    if(valor <= saldo && valor > 0){
      saldo -= valor;
      return true;
    }else{
      return false;
    }
  }
}
