/**
 * Ce fichier fait partie du projet blackjack.
 *
 * (c) 2026 paul
 * Tous droits réservés.
 */

package fr.univartois.butinfo.qdev.blackjack.card;


/**
 * Le type Card
 *
 * @author paul
 *
 * @version 0.1.0
 */
public final class Card {
    private Suit suit;
    private Value value;
    private boolean hidden;

    public Card(Suit suit, Value value) {
        this.suit = suit;
        this.value = value;
        this.hidden = false;
    }

    public Suit getSuit() {
        return suit;
    }

    public Value getValue() {
        return value;
    }

    public void turn() {
        hidden = !hidden;
    }

    public int getNumericValue() {
        if (hidden) {
            return 0;
        }
        return value.getValue();
    }

    @Override
    public String toString() {
        if (hidden) {
            return "**********";
        }
        return value + " of " + suit;
    }
}

