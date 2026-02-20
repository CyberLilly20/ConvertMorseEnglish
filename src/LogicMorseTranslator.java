import java.util.HashMap;
import java.util.Map;

public class LogicMorseTranslator {
    private Map<Character, String> letterToMorse = new HashMap<>();

    public LogicMorseTranslator() {
        letterToMorse.put('A', ".-");
        letterToMorse.put('B', "-...");
        letterToMorse.put('C', "-.-.");
        letterToMorse.put('D', "-..");
        letterToMorse.put('E', ".");
        letterToMorse.put('F', "..-.");
        letterToMorse.put('G', "--.");
        letterToMorse.put('H', "....");
        letterToMorse.put('I', "..");
        letterToMorse.put('J', ".---");
        letterToMorse.put('K', "-.-");
        letterToMorse.put('L', ".-..");
        letterToMorse.put('M', "--");
        letterToMorse.put('N', "-.");
        letterToMorse.put('O', "---");
        letterToMorse.put('P', ".--.");
        letterToMorse.put('Q', "--.-");
        letterToMorse.put('R', ".-.");
        letterToMorse.put('S', "...");
        letterToMorse.put('T', "-");
        letterToMorse.put('U', "..-");
        letterToMorse.put('V', "...-");
        letterToMorse.put('W', ".--");
        letterToMorse.put('X', "-..-");
        letterToMorse.put('Y', "-.--");
        letterToMorse.put('Z', "--..");

    }

    public String textToMorse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null!");
        }

        String upper = text.toUpperCase();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < upper.length(); i++) {
            char c = upper.charAt(i);

            if (c == ' ') {
                continue;
            }

            String morse = letterToMorse.get(c);
            if (morse == null) {
                throw new IllegalArgumentException("Ogiltig tecken: " + c + ". Endast A-Z och mellanslag är tillåtna.");

            }

            if (!result.isEmpty()) {
                result.append(" ");
            }
            result.append(morse);
        }

        return result.toString();
    }

    public String morseToText(String morseCode) {
        if (morseCode == null) {
            throw new IllegalArgumentException("Morse code must not be null");
        }

        morseCode = morseCode.trim();
        if (morseCode.isEmpty()) {
            return " ";
        }
        if (!isValidMorseCode(morseCode)) {
            throw new IllegalArgumentException("Morse code contains invalid characters. Only (.), dashes (-) and spaces are allowed.");
        }


        String[] parts = morseCode.split(" +");
        StringBuilder result = new StringBuilder();

        for (String part : parts) {
            Character letter = findLetterByMorse(part);
            if (letter == null) {
                throw new IllegalArgumentException("Invalid morse code: " + part);
            }
            result.append(letter);
        }
        return result.toString();
    }

    private boolean isValidMorseCode(String morseCode) {
        for (int i = 0; i < morseCode.length(); i++) {
            char c = morseCode.charAt(i);
            if (c != '.' && c != '-' && c != ' ') {
                return false;
            }
        }
        return true;
    }

    private Character findLetterByMorse(String morse) {
        for (Map.Entry<Character, String> entry : letterToMorse.entrySet()) {
            if (entry.getValue().equals(morse)) {
                return entry.getKey();
            }
        }
        return null;
    }
}
