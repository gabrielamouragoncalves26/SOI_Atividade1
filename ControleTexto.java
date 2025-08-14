/*
 * @author: Seu Nome
 */
package controle;

public class ControleTexto {

    public int contarPartes(String texto) {
        String[] partes = texto.split(";");
        return partes.length;
    }
}
