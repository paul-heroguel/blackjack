/**
 * Ce fichier fait partie du projet blackjack.
 *
 * (c) 2026 paul
 * Tous droits réservés.
 */

package fr.univartois.butinfo.qdev.blackjack.card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

    private List<Card> cards;

    private Deck() {
        cards = new ArrayList<>();
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card draw() {
        return cards.remove(0);
    }

    public void add(Card card) {
        cards.add(card);
    }

    public static Deck create52CardsDeck() {
        Deck deck = new Deck();

        for (Suit suit : Suit.values()) {
            for (Value value : Value.values()) {
                deck.add(new Card(suit, value));
            }
        }

        return deck;
    }
}

