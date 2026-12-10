public class Ex014 {
  public static void main(String[] args) {
    double primeiroLado = 3;
    double segundoLado = 5;
    double terceiroLado = 5;
    String tipoDoTriangulo;
    if(primeiroLado < segundoLado + terceiroLado && segundoLado < primeiroLado + terceiroLado && terceiroLado < primeiroLado + segundoLado){
      if(primeiroLado == segundoLado && primeiroLado == terceiroLado){
        tipoDoTriangulo = "Equilatero";
      }else if(primeiroLado == segundoLado || primeiroLado == terceiroLado || segundoLado == terceiroLado){
          tipoDoTriangulo = "Isosceles";
    }else{
      tipoDoTriangulo = "Escaleno";
    }
    System.out.println("Forma um triangulo tipo: "+ tipoDoTriangulo);
  }else{
    System.out.println("Nao forma um triangulo");
  }
}
}