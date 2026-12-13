public class Ex016 {
  public static void main(String[] args) {
    int numeroDoDia = 3;
    String diaDaSemana = "";
    String oQueVaiAcontecerNoDia = "";
    String materiaSegQuaSex = "Java";
    String materiaTerQui = "front-end";
    boolean imprime = true;
    switch (numeroDoDia) {
      case 1:
        diaDaSemana = "Domingo: ";
        oQueVaiAcontecerNoDia = "Folga";
        break;
      case 2:
      case 4:
      case 6:
        if (numeroDoDia == 2) {
          diaDaSemana = "Segunda: ";
        } else if (numeroDoDia == 4) {
          diaDaSemana = "Quarta: ";
        } else {
          diaDaSemana = "Sexta: ";
        }
        oQueVaiAcontecerNoDia = materiaSegQuaSex;
        break;
      case 3:
      case 5:
        if (numeroDoDia == 3) {
          diaDaSemana = "Terca: ";
        } else {
          diaDaSemana = "Quinta: ";
        }
        oQueVaiAcontecerNoDia = materiaTerQui;
        break;
      case 7:
        diaDaSemana = "Sabado: ";
        oQueVaiAcontecerNoDia = "Revisao e mini projeto";
        break;

      default:
        System.out.println("Dia Invalido");
        imprime = false;
        break;
    }
    if (imprime) {
      System.out.println(diaDaSemana + oQueVaiAcontecerNoDia);
    }
  }
}