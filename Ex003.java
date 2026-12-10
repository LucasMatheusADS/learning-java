public class Ex003 {
  public static void main(String[] args) {
    double medidaEmMetros = 4;
    double medidaEmKm = medidaEmMetros / 1000;
    double medidaEmCm = medidaEmMetros * 100;
    double medidaEmMm = medidaEmMetros * 1000;
    System.out.println(medidaEmMetros+ " Metros, sao "+medidaEmKm+" Km");
    System.out.println(medidaEmMetros+ " Metros, sao "+medidaEmCm+" Cm");
    System.out.println(medidaEmMetros+ " Metros, sao "+medidaEmMm+" mm");
  }
}
