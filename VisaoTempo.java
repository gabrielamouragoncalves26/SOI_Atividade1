/*
 * @author: Seu Nome
 */
package visao;

import controle.ControleTempo;

public class VisaoTempo {
    public static void main(String[] args) {
        ControleTempo controle = new ControleTempo();

        System.out.println("Tempo para percorrer vetor de 1000 posições: " 
                + controle.medirTempoPercorrerVetor(1000) + " segundos");

        System.out.println("Tempo para percorrer vetor de 10000 posições: " 
                + controle.medirTempoPercorrerVetor(10000) + " segundos");

        System.out.println("Tempo para percorrer vetor de 100000 posições: " 
                + controle.medirTempoPercorrerVetor(100000) + " segundos");
    }
}
