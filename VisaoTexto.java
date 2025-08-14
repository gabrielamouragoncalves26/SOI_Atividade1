/*
 * @author: Seu Nome
 */
package visao;

import java.util.Scanner;
import controle.ControleTexto;

public class VisaoTexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ControleTexto controle = new ControleTexto();

        System.out.println("Digite o texto:");
        String texto = sc.nextLine();

        int partes = controle.contarPartes(texto);
        System.out.println("Quantidade de partes: " + partes);

        sc.close();
    }
}
