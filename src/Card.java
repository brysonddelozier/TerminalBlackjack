public class Card {
    public Face face;
    public Suite suite;
    public int value;
    public boolean played;

    public void setFieldsFromNumInSuite(int numInSuite) {
        if (numInSuite == 1) {
            this.face = Face.Ace;
            this.value = 1;
        }
        else if (numInSuite == 2) {
            this.face = Face.Two;
            this.value = 2;
        }
        else if (numInSuite == 3) {
            this.face = Face.Three;
            this.value = 3;
        }
        else if (numInSuite == 4) {
            this.face = Face.Four;
            this.value = 4;
        }
        else if (numInSuite == 5) {
            this.face = Face.Five;
            this.value = 5;
        }
        else if (numInSuite == 6) {
            this.face = Face.Six;
            this.value = 6;
        }
        else if (numInSuite == 7) {
            this.face = Face.Seven;
            this.value = 7;
        }
        else if (numInSuite == 8) {
            this.face = Face.Eight;
            this.value = 8;
        }
        else if (numInSuite == 9) {
            this.face = Face.Nine;
            this.value = 9;
        }
        else if (numInSuite == 10) {
            face = Face.Ten;
            value = 10;
        }
        else if (numInSuite == 11) {
            this.face = Face.Jack;
            this.value = 10;
        }
        else if (numInSuite == 12) {
            this.face = Face.Queen;
            this.value = 10;
        }
        else if (numInSuite == 13) {
            this.face = Face.King;
            this.value = 10;
        }
        else {
            this.face = Face.Null;
            this.value = 0;
        }
    }
}
