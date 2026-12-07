# Blackjack

Jeu de Blackjack en console, en Java, contre un croupier.

Réalisé en TP (BUT Informatique, IUT de Lens, R3.04 Qualité de développement).

## Fonctionnement

- Paquet de 52 cartes mélangé
- Valeur des as calculée automatiquement (1 ou 11)
- Le joueur tire des cartes tant qu'il le souhaite
- Le croupier tire tant que sa main vaut moins de 16
- Victoire, défaite ou égalité selon les mains

## Conception

- `Player` : classe abstraite d'un joueur (main, valeur de la main)
- `HumanPlayer` et `House` : le joueur humain et le croupier
- `Card`, `Deck`, `Suit`, `Value` : les cartes et le paquet
- `BlackjackGame` : déroulement d'une partie

## Lancer

```bash
javac -d bin $(find src/main/java -name "*.java")
java -cp bin fr.univartois.butinfo.qdev.blackjack.Blackjack
```
