import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;


public class Deck {

    private List<Card> cards;
    private List<Card> discardedCards;

    public Deck() {

        this.cards = new ArrayList<>();
        this.discardedCards = new ArrayList<>();

        String[] suits = {"Corazones", "Diamantes", "Tréboles", "Picas"};
        String[] values = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

        for (String suit : suits) {
            String color = (suit.equals("Corazones") || suit.equals("Diamantes")) ? "Rojo" : "Negro";
            for (String value : values) {
                this.cards.add(new Card(suit, color, value));
            }
        }
    }

    public int size() {
        return this.cards.size();
    }


    public void shuffle() {
        Collections.shuffle(this.cards);
        System.out.println("Se mezcló el Deck.");
    }

    public Card head() {
        if (this.cards.isEmpty()) {
            System.out.println("No quedan cartas en el deck.");
            return null;
        }

        Card card = this.cards.remove(0);
        this.discardedCards.add(card);

        System.out.println("Salió: " + card.getSuit() + ", " + card.getColor() + ", " + card.getValue());
        System.out.println("Quedan " + this.cards.size() + " cartas en el deck.");
        return card;
    }

    public Card pick() {
        if (this.cards.isEmpty()) {
            System.out.println("No quedan cartas en el deck.");
            return null;
        }

        Random random = new Random();
        int randomIndex = random.nextInt(this.cards.size());
        Card card = this.cards.remove(randomIndex);
        this.discardedCards.add(card);

        System.out.println("Salió: " + card.getSuit() + ", " + card.getColor() + ", " + card.getValue());
        System.out.println("Quedan " + this.cards.size() + " cartas en el deck.");
        return card;
    }

    public List<Card> deal() {
        System.out.println("\n--- Repartiendo 5 cartas ---");
        List<Card> hand = new ArrayList<>();
        if (this.cards.size() < 5) {
            System.out.println("No hay suficientes cartas para repartir una mano de 5.");
        } else {
            for (int i = 0; i < 5; i++) {
                Card drawnCard = this.head();
                if (drawnCard != null) {
                    hand.add(drawnCard);
                }
            }
        }
        return hand;
    }
}