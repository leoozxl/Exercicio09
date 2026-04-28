import java.util.Scanner;

public class Exercicio6 {

    public static void relatorioNotas() {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[5];

        // Ler notas
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a nota do aluno " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        System.out.println("\n--- Notas da Turma ---");
        mostrarNotas(notas);

        double media = calcularMedia(notas);
        System.out.printf("\nMédia da turma: %.2f\n", media);

        double maior = encontrarMaior(notas);
        System.out.println("Maior nota: " + maior);

        int aprovados = contarAprovados(notas);
        System.out.println("Alunos aprovados: " + aprovados);

        sc.close();
    }

    public static void mostrarNotas(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Aluno " + (i + 1) + ": " + notas[i]);
        }
    }

    public static double calcularMedia(double[] notas) {
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        return soma / notas.length;
    }

    public static double encontrarMaior(double[] notas) {
        double maior = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }
        }

        return maior;
    }

    public static int contarAprovados(double[] notas) {
        int contador = 0;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 6.0) {
                contador++;
            }
        }

        return contador;
    }
}