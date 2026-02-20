import java.util.Scanner;

public class MainMorseTranslator {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        LogicMorseTranslator translator = new LogicMorseTranslator();

        System.out.println("--- Morse code translator! ---");
        System.out.println("1: Text to morse code");
        System.out.println("2: Morse code to text");
        System.out.println("Choose an option number: ");

        String choice = scan.nextLine();

        try {
            if ("1".equals(choice)) {
                System.out.print("Enter text A to Z and spaces: ");
                String text = scan.nextLine();
                String morse = translator.textToMorse(text);
                System.out.println("Morse code: " + morse);
            } else if ("2".equals(choice)) {
                System.out.print("Enter morse code letters separated by spaces: ");
                String morseCode = scan.nextLine();
                String text = translator.morseToText(morseCode);
                System.out.println("Text: " + text);

            } else {
                System.out.println("Invalid selection! Restart the program and choose an given option!");

            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        scan.close();
    }
}
