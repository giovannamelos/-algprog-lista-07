import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Double> notas = new ArrayList<>();

        while (true) {
            System.out.print("Digite uma nota (-1 para encerrar): ");
            double nota = sc.nextDouble();

            if (nota == -1) {
                break;
            }

            notas.add(nota);
        }

        System.out.println("\nQuantidade de valores lidos: " + notas.size());

        System.out.println("\nValores na ordem informada:");
        for (double valor : notas) {
            System.out.print(valor + " ");
        }

        System.out.println("\n\nValores na ordem inversa:");
        Collections.reverse(notas);

        for (double valor : notas) {
            System.out.println(valor);
        }

        double soma = 0;

        for (double valor : notas) {
            soma += valor;
        }

        double media = soma / notas.size();

        int acimaMedia = 0;
        int abaixoSete = 0;

        for (double valor : notas) {
            if (valor > media) {
                acimaMedia++;
            }

            if (valor < 7) {
                abaixoSete++;
            }
        }

        System.out.println("\nSoma dos valores: " + soma);
        System.out.println("Média dos valores: " + media);
        System.out.println("Quantidade acima da média: " + acimaMedia);
        System.out.println("Quantidade abaixo de 7: " + abaixoSete);

        System.out.println("\nPrograma encerrado.");

        sc.close();
    }
}