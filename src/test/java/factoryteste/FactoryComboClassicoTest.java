package factoryteste;

import produtos.*;
import interfaces.*;
import fabrica.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class FactoryComboClassicoTest {

    @Test
    void deveCriarApenasAFamiliaDeProdutosClassicos() {
        IComboFactory factory = new FactoryComboClassico();

        IHamburguer hamburguer = factory.criarHamburguer();
        IAcompanhamento acompanhamento = factory.criarAcompanhamento();
        IBebida bebida = factory.criarBebida();

        assertTrue(hamburguer instanceof HamburguerDeCarne, "O hambúrguer deveria ser de Carne");

        // Verifica se o acompanhamento é uma instância de BatataFrita.
        assertTrue(acompanhamento instanceof BatataFrita, "O acompanhamento deveria ser Batata Frita");

        // Verifica se a bebida é uma instância de Refrigerante.
        assertTrue(bebida instanceof Refrigerante, "A bebida deveria ser Refrigerante");
    }
}