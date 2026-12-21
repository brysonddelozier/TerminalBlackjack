public class Player {
    public Card[] cards = new Card[22];
    public int index = 0;
    public int score = 0;

    public void printCards() {
        for (int i = 0; i < this.index; i++) {
            System.out.print(cards[i].face);
            System.out.print(" of ");
            System.out.print(cards[i].suite);
            if (i < this.index - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
