/*
 * @author: Seu Nome
 */
package visao;

import java.util.Scanner;
import controle.ControleNumeros;

public class VisaoNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ControleNumeros controle = new ControleNumeros();

        int n;
        do {
            System.out.print("Digite o tamanho do vetor (máx. 100): ");
            n = sc.nextInt();
        } while (n > 100 || n <= 0);

        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o valor para posição " + (i + 1) + ": ");
            vetor[i] = sc.nextInt();
        }

        System.out.println("\nAnalisando o vetor...");
        controle.analisarVetor(vetor);

        sc.close();
    }
}
