import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestMorseTranslator {
    @Test
    public void testSingleLetterToMorse() {
        LogicMorseTranslator translator = new LogicMorseTranslator();
        String result = translator.textToMorse("F");
        assertEquals("..-.", result);
    }

    @Test
    public void testWordToMorse() {
        LogicMorseTranslator translator = new LogicMorseTranslator();
        String result = translator.textToMorse("HEJ");
        assertEquals(".... . .---", result);
    }

    @Test
    public void testMorseToTextSimple() {
        LogicMorseTranslator translator = new LogicMorseTranslator();
        String result = translator.morseToText(".... . .---");
        assertEquals("HEJ", result);
    }

    @Test
    public void testMorseToTextHelloWorldWithoutSpace() {
        LogicMorseTranslator translator = new LogicMorseTranslator();
        String result = translator.morseToText(".... . .-.. .-.. --- .-- --- .-. .-.. -..");
        assertEquals("HELLOWORLD", result);
    }

    @Test
    public void testTextToMorseHelloWorldIgnoringSpace() {
        LogicMorseTranslator translator = new LogicMorseTranslator();
        String result = translator.textToMorse("HELLO WORLD");
        assertEquals(".... . .-.. .-.. --- .-- --- .-. .-.. -..", result);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMorseToTextInvalidWord() {
        LogicMorseTranslator translator = new LogicMorseTranslator();
        translator.textToMorse("HEJ!");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMorseToTextInvalidMorse() {
        LogicMorseTranslator translator = new LogicMorseTranslator();
        translator.textToMorse("-.....-");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMorseToTextInvalidCharacters() {
        LogicMorseTranslator translator = new LogicMorseTranslator();
        translator.morseToText(".... . abc");

    }

}
