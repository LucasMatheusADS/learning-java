public class Ex001 {
  public static void main(String[] args) {
    int numero = 31;
    int sucessor = numero + 1;
    int antecessor = numero - 1;
    int dobro = numero * 2;
    int triplo = numero * 3;
    int restoDaDivisao = numero % 3;
    
    System.out.println("Sucessor de "+ numero +" e o numero "+ sucessor);
    System.out.println("Antecessor de "+ numero +" e o numero "+ antecessor);
    System.out.println("O Dobro de "+ numero +" e o numero "+ dobro);
    System.out.println("O Triplo de "+ numero +" e o numero "+ triplo);
    System.out.println("O Resto da divisao por 3, do "+ numero +" e o numero "+ restoDaDivisao);

  }
}