// Nome: Leonardo Esteves Gonçalves Filho 
// Matricula: 1261949296

public class Main { 
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30, 40, 50};
      Exercicio01.imprimirArray(numeros);
      int resultado = Exercicio02.somarArray(numeros);
        System.out.println("Soma: " + resultado);
        int maior = Exercicio3.encontrarMaior(numeros);
        System.out.println("Maior valor: " + maior);
    int total = Exercicio4.contarPares(numeros);
        System.out.println("Quantidade de pares: " + total);
        double media = Exercicio5.calcularMedia(numeros);
        System.out.printf("Média: %.2f\n", media);
        Exercicio6.relatorioNotas();
    }

    
}