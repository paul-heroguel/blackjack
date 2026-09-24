package fr.univartois.butinfo.qdev.blackjack;

import fr.univartois.butinfo.qdev.blackjack.game.BlackjackGame;

public final class Blackjack {

    private Blackjack() {
        throw new AssertionError();
    }

    public static void main(String[] args) {
        BlackjackGame game = new BlackjackGame();

        game.addPlayer(new HumanPlayer("Joueur 1"));

        game.play();
    }
}