
package produtos;
import interfaces.IBebida;

public class Refrigerante implements IBebida {
    @Override
    public void descrever() {
        System.out.println("-> Bebida: Refrigerante de cola 300ml.");
    }
}