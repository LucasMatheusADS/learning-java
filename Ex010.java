public class Ex010 {
  public static void main(String[] args) {
    double precoDaViagemCurta = 0.50;
    double precoDaViagemLonga = 0.45;
    double quantidadeDeKmDaViagem= 200;
    double limiteDoKm = 200;
    double valorDaViagem;

    if(quantidadeDeKmDaViagem <= limiteDoKm){
      valorDaViagem = quantidadeDeKmDaViagem * precoDaViagemCurta;
    }else{
      valorDaViagem = quantidadeDeKmDaViagem * precoDaViagemLonga;
    }
    System.out.println("O total da viagem de "+ quantidadeDeKmDaViagem +"km ficou "+ valorDaViagem);
  }
}