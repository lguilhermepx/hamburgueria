package produtos;
import interfaces.IHamburguer;

public class HamburguerDeCarne implements IHamburguer {
    @Override
    public void descrever() {
        System.out.println("-> Hambúrguer: Pão, bife de carne 150g e queijo.");
    }
}