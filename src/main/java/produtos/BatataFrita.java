package produtos;
import interfaces.IAcompanhamento;

public class BatataFrita implements IAcompanhamento {
    @Override
    public void descrever() {
        System.out.println("-> Acompanhamento: Porção de batata frita.");
    }
}