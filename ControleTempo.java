/*
 * @author: Seu Nome
 */
package controle;

public class ControleTempo {

    public long medirTempoPercorrerVetor(int tamanho) {
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = 0;
        }

        long inicio = System.currentTimeMillis();

        for (int valor : vetor) {
            int temp = valor;
        }

        long fim = System.currentTimeMillis();
        return (fim - inicio) / 1000;
    }
}
