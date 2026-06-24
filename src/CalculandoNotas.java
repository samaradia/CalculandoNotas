public class CalculandoNotas {
    String nome;
    double nota1;
    double nota2;

    void mostrarResultado(){
        double media = (nota1 + nota2) / 2;
        System.out.printf("Aluno: %s", nome);
        System.out.printf("\nNota1: %.1f", nota1);
        System.out.printf("\nNota2: %.1f", nota2);
        System.out.printf("\nMédia: %.1f", media);

        if(media >= 7.0){
            System.out.println("\nSituação: Aprovado!");
        } else {
            System.out.println("\nSituação: Reprovado!");
        }
    }
}
