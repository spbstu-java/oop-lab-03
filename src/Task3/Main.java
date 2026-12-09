package Task3;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {

    private static final String DEFAULT_DICTIONARY = "dictionary.txt";

    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : DEFAULT_DICTIONARY;

        Dictionary dictionary = new Dictionary();
        try {
            dictionary.load(filePath);
        } catch (FileReadException e) {
            System.out.println("File read error: " + e.getMessage());
            return;
        } catch (InvalidFileFormatException e) {
            System.out.println("Invalid dictionary format: " + e.getMessage());
            return;
        }

        System.out.println("Loaded entries: " + dictionary.size());
        System.out.println("Enter the text to translate (empty input to exit):");

        try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
            String text = scanner.hasNextLine() ? scanner.nextLine() : "";

            if (text.trim().isEmpty()) {
                System.out.println("Empty input, program stopped");
                return;
            }

            System.out.println("Translation: " + new Translator(dictionary).translate(text));
        }
    }
}
