package fabrica;

import interfaces.*;
import produtos.*;

public class FactoryComboClassico implements IComboFactory {
    @Override
    public IHamburguer criarHamburguer() {
        return new HamburguerDeCarne();
    }
    @Override
    public IAcompanhamento criarAcompanhamento() {
        return new BatataFrita();
    }
    @Override
    public IBebida criarBebida() {
        return new Refrigerante();
    }
}