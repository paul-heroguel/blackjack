/**
 * Ce fichier fait partie du projet blackjack.
 *
 * (c) 2026 paul
 * Tous droits réservés.
 */

package fr.univartois.butinfo.qdev.blackjack.card;


/**
 * Le type Value
 *
 * @author paul
 *
 * @version 0.1.0
 */
public enum Value {
    AS(1),
    DEUX(2),
    TROIS(3),
    QUATRE(4),
    CINQ(5),
    SIX(6),
    SEPT(7),
    HUIT(8),
    NEUF(9),
    DIX(10),
    VALET(10),
    DAME(10),
    ROI(10);

    private int value;

    /**
     * Crée une nouvelle instance de Value.
     * @param value
     */
    Value(int value) {
        this.value = value;
    }

    /**
     * @return
     */
    public int getValue() {
        return value;
    }

}

