public class Ex019 {
  public static void main(String[] args) {
    double[] notas = {7.5, 8, 6, 9.5, 10};
    double somaTotalDasNotas = 0;
    double mediaTotalDasNotas;
    for (double nota : notas) {
      somaTotalDasNotas += nota;
    }
    mediaTotalDasNotas = somaTotalDasNotas / notas.length;
    
    System.out.println("A Soma Total das notas da turma foi: "+ somaTotalDasNotas + ". E a media total foi de: "+ mediaTotalDasNotas);
  }
}