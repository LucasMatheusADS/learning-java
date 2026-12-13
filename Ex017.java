public class Ex017 {
  public static void main(String[] args) {
    double primeiraNota = 6;
    double segundaNota = 6;
    double terceiraNota = 6;
    int numerodefalta = 15;
    double mediaDasNotas = (primeiraNota + segundaNota + terceiraNota) / 3;
    double mediaDoColegio = 7;
    double mediaDaRecuperacao = 5;
    int limiteDeFalta = 10;
    boolean frequenciaOK = true;

    if (numerodefalta > limiteDeFalta) {
      frequenciaOK = false;
    }

    if (mediaDasNotas >= mediaDoColegio && frequenciaOK) {
      if (mediaDasNotas == mediaDoColegio && numerodefalta == limiteDeFalta) {
        System.out.println("Aprovado(media " + mediaDasNotas + ") Os dois no limite!");
      } else {
        System.out.println("Aprovado (media " + mediaDasNotas + ")");
      }
    } else if (mediaDasNotas >= mediaDaRecuperacao && mediaDasNotas < mediaDoColegio && frequenciaOK) {
      System.out.println("Recuperacao(media " + mediaDasNotas + ")");
    } else if (mediaDasNotas < mediaDoColegio && frequenciaOK) {
      System.out.println("Reprovado por nota");
    } else if (mediaDasNotas >= mediaDaRecuperacao && !frequenciaOK) {
      System.out.println("Reprovado por falta");
    } else if(mediaDasNotas < mediaDoColegio && !frequenciaOK){
      System.out.println("Reprovado por nota e falta");
    }
  }
}