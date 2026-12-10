public class Ex012 {
  public static void main(String[] args) {
    int ano = 2000;
    String anoBissexto;
    if((ano % 4 == 0) && (ano % 100 != 0) || (ano % 400 == 0)){
      anoBissexto = "Sim";
    }else{
      anoBissexto = "Nao";
    }
    System.out.println("O ano "+ano+" e bissexto: "+anoBissexto);
  }
}
