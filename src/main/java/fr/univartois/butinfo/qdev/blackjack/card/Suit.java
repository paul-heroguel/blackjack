/**
 * Ce fichier fait partie du projet blackjack.
 *
 * (c) 2026 paul
 * Tous droits réservés.
 */

package fr.univartois.butinfo.qdev.blackjack.card;

public enum Suit {
    PIQUE("♠"),
    TREFLE("♣"),
    CARREAU("♦"),
    COEUR("♥");

    private String symbol;

    Suit(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }
}
