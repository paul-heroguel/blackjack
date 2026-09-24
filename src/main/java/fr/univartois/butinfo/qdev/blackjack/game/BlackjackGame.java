package fr.univartois.butinfo.qdev.blackjack.game;
import java.util.ArrayList;
import java.util.List;

import fr.univartois.butinfo.qdev.blackjack.House;
import fr.univartois.butinfo.qdev.blackjack.Player;
import fr.univartois.butinfo.qdev.blackjack.card.Deck;

public class BlackjackGame {

    private Deck deck;
    private List<Player> players;
    private House house;

    public BlackjackGame() {
        deck = Deck.create52CardsDeck();
        deck.shuffle();

        players = new ArrayList<>();
        house = new House();
    }
    
    public void addPlayer(Player player) {
        players.add(player);
    }

    public List<Player> getPlayers() {
        return players;
    }

    public House getHouse() {
        return house;
    }

    public Deck getDeck() {
        return deck;
    }
    
    public void play() {
        for (Player player : players) {
            player.addCard(deck.draw());
            player.addCard(deck.draw());
        }

        house.addCard(deck.draw());
        house.addCard(deck.draw());

        for (Player player : players) {
            while (player.wantsCard() && !player.isBust()) {
                player.addCard(deck.draw());
            }
        }

        while (house.wantsCard()) {
            house.addCard(deck.draw());
        }
        
        displayResults();
    }
    
    private void displayResults() {
        for (Player player : players) {
            if (player.isBust()) {
                System.out.println(player.getName() + " a perdu.");
            } else if (house.isBust()) {
                System.out.println(player.getName() + " a gagné.");
            } else if (player.getHandValue() > house.getHandValue()) {
                System.out.println(player.getName() + " a gagné.");
            } else if (player.getHandValue() < house.getHandValue()) {
                System.out.println(player.getName() + " a perdu.");
            } else {
                System.out.println(player.getName() + " pousse.");
            }
        }
    }
    
    
}