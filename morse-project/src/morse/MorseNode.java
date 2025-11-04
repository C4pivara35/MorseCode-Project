package morse;

public class MorseNode {
    public Character value;
    public MorseNode left;  // ponto (.)
    public MorseNode right; // traço (-)

    public MorseNode() {
        this.value = null;
    }

    public MorseNode(Character value) {
        this.value = value;
    }

    public String toString() {
        return value == null ? "-" : value.toString();
    }
}
