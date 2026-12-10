public class Ex007 {
  public static void main(String[] args) {
    double altura = 4;
    double largura = 3;
    double metrosPorLitros = 2;
    double area = altura * largura;
    double tinta = area / metrosPorLitros;
    System.out.println("Uma parede com "+ altura + "m de Altura e "+ largura +"m de largura");
    System.out.println("Precisa de "+ tinta + "L para pintar a area de "+ area);
  }
}
