package fr.univartois.butinfo.qdev.blackjack;

public class House extends Player {

    public House() {
        super("House");
    }

    @Override
    public boolean wantsCard() {
        return getHandValue() < 16;
    }
}