import exceptions.*;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Path dictionaryPath = Paths.get(
                args.length > 0 ? args[0] : "dictionary.txt"
        );

        try {
            Dictionary dictionary = Dictionary.load(dictionaryPath);

            System.out.println("Records in dictionary: " +
                    dictionary.getWords().size());

            Translator translator = new Translator(
                    dictionary.getWords()
            );

            Scanner scanner = new Scanner(System.in);

            System.out.println("\nEnter text to translate:");
            String text = scanner.nextLine();

            String translatedText = translator.translate(text);

            System.out.println("\nTranslate:");
            System.out.println(translatedText);

        } catch (FileReadException e) {
            System.err.println("Error while reading file: " + e.getMessage());
        } catch (InvalidFileFormatException e) {
            System.err.println("Bad file format: " +
                    e.getMessage());
        }
    }
}