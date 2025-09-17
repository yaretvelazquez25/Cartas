//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Deck myDeck = new Deck();
        System.out.println("Deck recién creado. Número de cartas: " + myDeck.size());

        System.out.println("\n====================================\n");

        // Mezclamos el deck
        myDeck.shuffle();

        System.out.println("\n====================================\n");

        System.out.println("'head' Saca la primer carta:");
        myDeck.head();

        System.out.println("\n====================================\n");
        System.out.println("'pick' Saca una carta al azar:");
        myDeck.pick();

        System.out.println("\n====================================\n");

        List<Card> myHand = myDeck.deal();
        if (!myHand.isEmpty()) {
            System.out.println("\nMano repartida:");
            for (Card cardInHand : myHand) {
                System.out.println("- " + cardInHand);
            }
        }

        System.out.println("\n====================================\n");
        System.out.println("Finalmente, quedan " + myDeck.size() + " cartas en el deck.");
    }
}