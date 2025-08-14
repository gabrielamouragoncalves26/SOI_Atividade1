/*
 * @author: Seu Nome
 */
package controle;

public class ControleNumeros {

    public void analisarVetor(int[] vetor) {
        for (int numero : vetor) {
            if (numero % 2 != 0) {
                System.out.println(numero + " é ímpar");
            } else if (numero % 10 == 0) {
                System.out.println(numero + " é par e múltiplo de 10");
            }
        }
    }
}
