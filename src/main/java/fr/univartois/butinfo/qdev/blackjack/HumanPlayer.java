package fr.univartois.butinfo.qdev.blackjack;

import java.util.Scanner;

public class HumanPlayer extends Player {

    private Scanner scanner;

    public HumanPlayer(String name) {
        super(name);
        scanner = new Scanner(System.in);
    }

    @Override
    public boolean wantsCard() {
        System.out.print("Voulez-vous tirer une carte ? (o/n) ");
        String answer = scanner.nextLine();

        return answer.equalsIgnoreCase("o");
    }

    public void win() {
        System.out.println(getName() + " a gagné.");
    }

    public void lose() {
        System.out.println(getName() + " a perdu.");
    }

    public void push() {
        System.out.println(getName() + " pousse.");
    }
}
