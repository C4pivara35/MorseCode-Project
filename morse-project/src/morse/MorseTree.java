package morse;

public class MorseTree {
    private MorseNode root;

    public MorseTree() {
        root = new MorseNode(); // nó raiz vazio
    }

    public MorseNode getRoot() {
        return root;
    }

    public void clear() {
        root = new MorseNode();
    }

    public void insertChar(char c) {
        String morse = MorseCodeMap.getMorseFor(c);
        if (morse == null) return;
        MorseNode current = root;
        for (char symbol : morse.toCharArray()) {
            if (symbol == '.') {
                if (current.left == null) current.left = new MorseNode();
                current = current.left;
            } else if (symbol == '-') {
                if (current.right == null) current.right = new MorseNode();
                current = current.right;
            } else {
            }
        }
        current.value = Character.toUpperCase(c);
    }

    public void buildFromText(String text) {
        clear();
        if (text == null) return;
        text = text.toUpperCase();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (MorseCodeMap.getMorseFor(c) != null) {
                insertChar(c);
            }
        }
    }


    public Character decodeLetterUsingTree(String morse) {
        MorseNode current = root;
        for (char symbol : morse.toCharArray()) {
            if (current == null) return null;
            if (symbol == '.') current = current.left;
            else if (symbol == '-') current = current.right;
            else return null;
        }
        return current == null ? null : current.value;
    }
}
