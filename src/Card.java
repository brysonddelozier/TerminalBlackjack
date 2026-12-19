public class Card {
    public Face face;
    public Suite suite;
    public int deckSpot;
    public int value;
    public boolean played;

    public Face faceFromValue(int value) {
        if (value == 1) {
            return Face.Ace;
        }
        else if (value == 2) {
            return Face.Two;
        }
        else if (value == 3) {
            return Face.Three;
        }
        else if (value == 4) {
            return Face.Four;
        }
        else if (value == 5) {
            return Face.Five;
        }
        else if (value == 6) {
            return Face.Six;
        }
        else if (value == 7) {
            return Face.Seven;
        }
        else if (value == 8) {
            return Face.Eight;
        }
        else if (value == 9) {
            return Face.Nine;
        }
        else if (value == 10) {
            return Face.Ten;
        }
        else if (value == 11) {
            return Face.Jack;
        }
        else if (value == 12) {
            return Face.Queen;
        }
        else if (value == 13) {
            return Face.King;
        }
        return Face.Null;
    }
}
