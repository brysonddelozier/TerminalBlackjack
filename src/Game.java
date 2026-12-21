import java.util.concurrent.ThreadLocalRandom;
import java.util.Scanner;

public class Game {
    public Card[] deck = new Card[52];

    public void game(Card[] deck) {
        deck = initializeDeck();
        boolean playing = true;
        Player dealer = new Player();
        Player player = new Player();
        Card firstCard = drawCard();
        dealer.cards[0] = firstCard;
        dealer.index += 1;
        dealer.score += firstCard.value;
        while (playing) {
            System.out.println("Draw a card?");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.nextLine();
            if (response.equals("yes")) {
                Card drawnCard = drawCard();
                System.out.print(drawnCard.face);
                System.out.print(" of ");
                System.out.println(drawnCard.suite);

                if (drawnCard.face == Face.Ace) {
                    System.out.println("You drew an Ace. Would you like it to be worth 1 or 11?");
                    String aceResponse = scanner.nextLine();
                    if (aceResponse.equals("1")) {
                        player.cards[player.index] = drawnCard;
                        player.index += 1;
                        player.score += drawnCard.value;
                    }
                    else if (aceResponse.equals("11")) {
                        player.cards[player.index] = drawnCard;
                        player.index += 1;
                        player.score += 11;
                    }
                    else {
                        System.out.println("Improper input. Setting 'playing' false.");
                        playing = false;
                    }
                }
                else {
                    player.cards[player.index] = drawnCard;
                    player.index += 1;
                    player.score += drawnCard.value;
                }

                System.out.print("Dealer Cards: ");
                dealer.printCards();
                System.out.print("Dealer Score: ");
                System.out.println(dealer.score);

                System.out.print("Player Cards: ");
                player.printCards();
                System.out.print("Player Score: ");
                System.out.println(player.score);

                if (player.score > 21) {
                    System.out.println("Player busted. The dealer wins.");
                    playing = false;
                }
            }
            else if (response.equals("no")) {
                Card secondCard = drawCard();
                dealer.cards[1] = secondCard;
                dealer.index += 1;
                dealer.score += secondCard.value;

                System.out.print("Dealer Cards: ");
                dealer.printCards();
                System.out.print("Dealer Score: ");
                System.out.println(dealer.score);

                System.out.print("Player Cards: ");
                player.printCards();
                System.out.print("Player Score: ");
                System.out.println(player.score);

                if (dealer.score > player.score) {
                    System.out.print("Dealer wins.");
                    playing = false;
                }

                while (dealer.score < player.score) {
                    Card nextCard = drawCard();
                    dealer.cards[dealer.index] = nextCard;
                    dealer.index += 1;
                    dealer.score += nextCard.value;

                    System.out.print(nextCard.face);
                    System.out.print(" of ");
                    System.out.println(nextCard.suite);

                    System.out.print("Dealer Cards: ");
                    dealer.printCards();
                    System.out.print("Dealer Score: ");
                    System.out.println(dealer.score);

                    System.out.print("Player Cards: ");
                    player.printCards();
                    System.out.print("Player Score: ");
                    System.out.println(player.score);

                    if (dealer.score > 21) {
                        System.out.println("The dealer busted. Player wins.");
                        playing = false;
                        break;
                    }
                }

                if (dealer.score == player.score) {
                    System.out.println("Tie");
                    playing = false;
                }

                if (dealer.score > player.score) {
                    System.out.println("Dealer wins.");
                    playing = false;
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

            card.drawn = false;

            deck[i] = card;
        }
        return deck;
    }


    private Card drawCard() {
        boolean cardFound = false;
        Card card = new Card();
        while (!cardFound) {
            int rand = ThreadLocalRandom.current().nextInt(0, 52);
            card = deck[rand];
            if (!card.drawn) {
                cardFound = true;
                card.drawn = true;
            }
        }
        return card;
    }
}
