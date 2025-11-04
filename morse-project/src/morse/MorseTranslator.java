package morse;

import java.util.StringJoiner;

public class MorseTranslator {

    public static String textToMorse(String text) {
        if (text == null) return "";
        text = text.toUpperCase();
        StringBuilder sb = new StringBuilder();
        String[] words = text.split("\\s+");
        for (int w = 0; w < words.length; w++) {
            String word = words[w];
            StringJoiner sj = new StringJoiner(" ");
            for (char c : word.toCharArray()) {
                String m = MorseCodeMap.getMorseFor(c);
                if (m != null) sj.add(m);
            }
            sb.append(sj.toString());
            if (w < words.length - 1) sb.append(" / ");
        }
        return sb.toString();
    }

    public static String morseToText(String morse) {
        if (morse == null) return "";
        StringBuilder out = new StringBuilder();
        String[] words = morse.trim().split("\\s*/\\s*");
        for (int w = 0; w < words.length; w++) {
            String word = words[w].trim();
            if (word.isEmpty()) continue;
            String[] letters = word.split("\\s+");
            for (String l : letters) {
                Character ch = MorseCodeMap.getCharFor(l);
                if (ch != null) out.append(ch);
                else out.append('?');
            }
            if (w < words.length - 1) out.append(' ');
        }
        return out.toString();
    }
}
