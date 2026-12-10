public class Ex008 {
  public static void main(String[] args) {
    int velocidadeDoCarro = 90;
    double valorDaMultaPorKm = 7;
    int limiteDeVelocidade = 80;
    
    if(velocidadeDoCarro > limiteDeVelocidade){
      int velocidadeAcimaDoLimite = velocidadeDoCarro - limiteDeVelocidade;
      double valorDaMulta = velocidadeAcimaDoLimite * valorDaMultaPorKm;
      System.out.println("Voce foi multado em "+ valorDaMulta);
    }else{
      System.out.println("Boa viagem");
    }

  }
}
