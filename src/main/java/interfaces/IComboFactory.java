package interfaces;

import produtos.*;

public interface IComboFactory {
    IHamburguer criarHamburguer();
    IAcompanhamento criarAcompanhamento();
    IBebida criarBebida();
}