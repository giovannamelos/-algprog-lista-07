import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Double> salarios = new ArrayList<>();
        int[] contadores = new int[9];

        System.out.print("Digite a quantidade de vendedores: ");
        int quantidade = sc.nextInt();

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite o valor das vendas brutas do vendedor " + (i + 1) + ": ");
            double vendas = sc.nextDouble();

            double salario = 200 + (vendas * 0.09);
            salarios.add(salario);

            int faixa = (int) salario / 100 - 2;

            if (faixa >= 0 && faixa < 8) {
                contadores[faixa]++;
            } else {
                contadores[8]++;
            }
        }

        String[] faixas = {
                "$200 - $299",
                "$300 - $399",
                "$400 - $499",
                "$500 - $599",
                "$600 - $699",
                "$700 - $799",
                "$800 - $899",
                "$900 - $999",
                "$1000 em diante"
        };

        System.out.println("\nQuantidade de vendedores por faixa salarial:");

        for (int i = 0; i < contadores.length; i++) {
            System.out.println(faixas[i] + ": " + contadores[i]);
        }

        sc.close();
    }
}