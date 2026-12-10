public class Ex006 {
  public static void main(String[] args) {
    int diasUtilizados = 3;
    double kmRodados = 200;
    double precoDiaria = 60;
    double precoDoKm = 15 / 100d;
    double diasAsepagar = diasUtilizados * precoDiaria;
    double kmAsepagar = kmRodados * precoDoKm;
    double totalAsePagar = diasAsepagar + kmAsepagar;
    System.out.println("O total de dias foram "+ diasUtilizados + " e km rodados foi "+ kmRodados);
    System.out.println("O total a se pagar e "+ totalAsePagar);
  }
}
