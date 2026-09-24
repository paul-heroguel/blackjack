package fr.univartois.butinfo.qdev.blackjack;

import java.util.ArrayList;
import java.util.List;

import fr.univartois.butinfo.qdev.blackjack.card.Card;

public abstract class Player {

    private String name;
    private List<Card> hand;

    protected Player(String name) {
        this.name = name;
        this.hand = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Card> getHand() {
        return hand;
    }

    public void addCard(Card card) {
        hand.add(card);
    }

    public int getHandValue() {
        int total = 0;
        int aces = 0;

        for (Card card : hand) {
            total += card.getNumericValue();
            if (card.getNumericValue() == 1) {
                aces++;
            }
        }

        if (aces > 0 && total + 10 <= 21) {
            total += 10;
        }

        return total;
    }

    public boolean isBust() {
        return getHandValue() > 21;
    }

    public abstract boolean wantsCard();
}