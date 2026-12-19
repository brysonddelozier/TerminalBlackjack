import java.util.concurrent.ThreadLocalRandom;
import java.util.Scanner;

public class Game {
    public Card[] deck = new Card[52];

    public void game(Card[] deck) {
        deck = initializeDeck();
        boolean playing = true;
        int playerScore = 0;
        while (playing) {
            System.out.println("Draw a card?");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.nextLine();
            if (response.equals("yes")) {
                boolean cardFound = false;
                while (!cardFound) {
                    int rand = ThreadLocalRandom.current().nextInt(0, 52);
                    Card card = deck[rand];
                    if (!card.played) {
                        cardFound = true;
                        card.played = true;
                        playerScore += card.value;
                        System.out.print(card.face);
                        System.out.print(" of ");
                        System.out.print(card.suite);
                        System.out.print(" ");
                        System.out.println(card.played);
                        System.out.print("playerScore: ");
                        System.out.println(playerScore);
                    }
                }
            }
            else {
                System.out.println("improper input, setting 'playing' to false");
                playing = false;
            }
        }
    }

    private Card[] initializeDeck(){
        for (int i = 0; i < 52; i++) {
            Card card = new Card();

            if (i < 13) {
                card.suite = Suite.Clubs;
            }
            else if (i < 26) {
                card.suite = Suite.Diamonds;
            }
            else if (i < 39) {
                card.suite = Suite.Hearts;
            }
            else {
                card.suite = Suite.Spades;
            }

            int numInSuite = (i+1) % 13;
            if (numInSuite == 0) {
                numInSuite = 13;
            }

            card.setFieldsFromNumInSuite(numInSuite);

            card.played = false;

            deck[i] = card;
        }
        return deck;
    }
}
