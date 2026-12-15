public class Ex024 {
  public static void main(String[] args) {
    double[] notasDosAlunos = {8.5, 4, 6.5, 9, 3.5, 7};
    double mediaDosAlunos = 0;
    double mediaDoColegio = 7;
    double mediaDeRecuperacao = 5;
    int aprovados = 0;
    int recuperacao = 0;
    int reprovados = 0;
    int posicaoDaMaiorNota = 0;
    double maiorNota = notasDosAlunos[0];
    for (int i = 0; i < notasDosAlunos.length; i++) {
      mediaDosAlunos += notasDosAlunos[i];
      if(notasDosAlunos[i] > maiorNota){
          maiorNota = notasDosAlunos[i];
          posicaoDaMaiorNota = i;
      }
      if(notasDosAlunos[i] >= mediaDoColegio){
        aprovados++;
        }else if(notasDosAlunos[i] >= mediaDeRecuperacao){
        recuperacao++;
        }else{
        reprovados++;
      }
        }
    System.out.println("Media de notas da turma: "+ mediaDosAlunos / notasDosAlunos.length);
    System.out.println("Quantidade de Alunos Aprovados: "+ aprovados);
    System.out.println("Quantidade de Alunos recuperacao: "+ recuperacao);
    System.out.println("Quantidade de Alunos Reprovados: "+ reprovados);
    System.out.println("Maior Nota da turma foi "+ maiorNota+" na posicao "+ posicaoDaMaiorNota);
      }
    }